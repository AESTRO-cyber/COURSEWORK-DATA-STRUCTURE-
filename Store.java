import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Keeps all data in memory and saves it to data.bin after every change. */
final class Store implements Serializable {
    private static final Path FILE = Path.of("data.bin");

    final List<Models.User> users = new ArrayList<>();
    final List<Models.Entry> entries = new ArrayList<>();
    final List<Models.Feedback> feedback = new ArrayList<>();
    private int lastId = 1000;

    int newId() { return ++lastId; }

    static Store load() throws Exception {
        if (!Files.exists(FILE)) return new Store();
        try (var in = new ObjectInputStream(Files.newInputStream(FILE))) {
            return (Store) in.readObject();
        }
    }

    void save() throws IOException {
        Path tmp = Path.of("data.tmp");
        try (var out = new ObjectOutputStream(Files.newOutputStream(tmp))) {
            out.writeObject(this);
        }
        Files.move(tmp, FILE, StandardCopyOption.REPLACE_EXISTING);
    }

    Models.User byEmail(String email) {
        return users.stream().filter(u -> u.email().equalsIgnoreCase(email)).findFirst().orElse(null);
    }

    List<Models.Entry> of(int userId, String type) {
        return entries.stream()
                .filter(e -> e.userId() == userId && e.type().equals(type))
                .sorted(Comparator.comparing(Models.Entry::date).reversed())
                .toList();
    }

    double total(int userId, String type) {
        return of(userId, type).stream().filter(Models.Entry::done).mapToDouble(Models.Entry::cost).sum();
    }
}
