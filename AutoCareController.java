import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/** Coordinates AutoCare record operations and the project's data structures. */
final class AutoCareController {
    private final Store store;
    private final Deque<Models.Entry> recentQueue = new ArrayDeque<>();
    private final Deque<Models.Entry> deletedStack = new ArrayDeque<>();

    AutoCareController(Store store) {
        this.store = store;
        for (Models.Entry entry : store.entries) enqueueRecent(entry);
    }

    void add(Models.Entry entry) throws IOException {
        validate(entry, null);
        store.entries.add(entry);
        enqueueRecent(entry);
        store.save();
    }

    void update(Models.Entry replacement) throws IOException {
        int index = indexOf(replacement.id());
        if (index < 0) throw new IllegalArgumentException("Record was not found.");
        validate(replacement, replacement.id());
        store.entries.set(index, replacement);
        enqueueRecent(replacement);
        store.save();
    }

    void delete(int id, int ownerId) throws IOException {
        int index = indexOf(id);
        if (index < 0 || store.entries.get(index).userId() != ownerId)
            throw new IllegalArgumentException("Record was not found for this profile.");
        deletedStack.push(store.entries.remove(index));
        store.save();
    }

    boolean undoDelete(int ownerId) throws IOException {
        while (!deletedStack.isEmpty()) {
            Models.Entry entry = deletedStack.pop();
            if (entry.userId() == ownerId && indexOf(entry.id()) < 0) {
                store.entries.add(entry);
                store.save();
                return true;
            }
        }
        return false;
    }

    List<Models.Entry> linearSearch(int userId, String criterion, String query) {
        String search = query.strip().toLowerCase();
        LinkedList<Models.Entry> matches = new LinkedList<>();
        if (search.isEmpty()) return matches;
        for (Models.Entry entry : store.entries) {
            if (entry.userId() != userId) continue;
            String value = switch (criterion) {
                case "Vehicle" -> entry.vehicle();
                case "Date" -> entry.date().toString();
                default -> entry.title();
            };
            if (value.toLowerCase().contains(search)) matches.add(entry);
        }
        return matches;
    }

    List<Models.Entry> binarySearchDate(int userId, String query) {
        LocalDate target = LocalDate.parse(query.strip());
        List<Models.Entry> sorted = mergeSort(userRecords(userId), Comparator.comparing(Models.Entry::date));
        int low = 0, high = sorted.size() - 1, found = -1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int comparison = sorted.get(middle).date().compareTo(target);
            if (comparison == 0) { found = middle; break; }
            if (comparison < 0) low = middle + 1; else high = middle - 1;
        }
        LinkedList<Models.Entry> results = new LinkedList<>();
        if (found < 0) return results;
        int first = found;
        while (first > 0 && sorted.get(first - 1).date().equals(target)) first--;
        for (int i = first; i < sorted.size() && sorted.get(i).date().equals(target); i++) results.add(sorted.get(i));
        return results;
    }

    List<Models.Entry> sorted(int userId, String by, boolean ascending) {
        Comparator<Models.Entry> order = by.equals("Amount")
                ? Comparator.comparingDouble(Models.Entry::cost)
                : Comparator.comparing(Models.Entry::date);
        if (!ascending) order = order.reversed();
        return mergeSort(userRecords(userId), order);
    }

    List<Models.Entry> recent(int max) {
        ArrayList<Models.Entry> result = new ArrayList<>(recentQueue);
        if (result.size() > max) return new ArrayList<>(result.subList(result.size() - max, result.size()));
        return result;
    }

    private List<Models.Entry> userRecords(int userId) {
        ArrayList<Models.Entry> result = new ArrayList<>();
        for (Models.Entry entry : store.entries) if (entry.userId() == userId) result.add(entry);
        return result;
    }

    private void enqueueRecent(Models.Entry entry) {
        recentQueue.removeIf(old -> old.id() == entry.id());
        recentQueue.offer(entry);
        while (recentQueue.size() > 10) recentQueue.poll();
    }

    private int indexOf(int id) {
        for (int i = 0; i < store.entries.size(); i++) if (store.entries.get(i).id() == id) return i;
        return -1;
    }

    private void validate(Models.Entry entry, Integer ignoredId) {
        Category.fromStorageKey(entry.type());
        if (entry.title() == null || entry.title().strip().isEmpty())
            throw new IllegalArgumentException("Title cannot be empty.");
        if (entry.date().isBefore(LocalDate.of(2000, 1, 1)) || entry.date().isAfter(LocalDate.now().plusYears(2)))
            throw new IllegalArgumentException("Date must be between 2000 and two years from today.");
        if (!Double.isFinite(entry.cost()) || entry.cost() < 0 || !Double.isFinite(entry.qty()) || entry.qty() < 0 || entry.odometer() < 0)
            throw new IllegalArgumentException("Amount, quantity and odometer must be valid non-negative numbers.");
        if (entry.done() && entry.date().isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Completed records cannot have a future date.");
        if (entry.type().equals("vehicle")) {
            for (Models.Entry old : store.entries)
                if (old.userId() == entry.userId() && old.type().equals("vehicle")
                        && old.title().equalsIgnoreCase(entry.title()) && (ignoredId == null || old.id() != ignoredId))
                    throw new IllegalArgumentException("That vehicle plate is already registered.");
        } else if (store.entries.stream().noneMatch(vehicle -> vehicle.userId() == entry.userId()
                && vehicle.type().equals("vehicle") && vehicle.title().equals(entry.vehicle()))) {
            throw new IllegalArgumentException("Add the vehicle before recording its service, parts or fuel.");
        }
    }

    /** Stable merge sort used for date and cost views. */
    private static List<Models.Entry> mergeSort(List<Models.Entry> source, Comparator<Models.Entry> comparator) {
        if (source.size() < 2) return new ArrayList<>(source);
        int middle = source.size() / 2;
        List<Models.Entry> left = mergeSort(source.subList(0, middle), comparator);
        List<Models.Entry> right = mergeSort(source.subList(middle, source.size()), comparator);
        ArrayList<Models.Entry> result = new ArrayList<>(source.size());
        int i = 0, j = 0;
        while (i < left.size() && j < right.size())
            result.add(comparator.compare(left.get(i), right.get(j)) <= 0 ? left.get(i++) : right.get(j++));
        while (i < left.size()) result.add(left.get(i++));
        while (j < right.size()) result.add(right.get(j++));
        return result;
    }
}
