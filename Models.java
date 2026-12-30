import java.io.Serializable;
import java.time.LocalDate;

/** The two kinds of data the system saves. */
final class Models {
    record User(int id, String name, String email, String salt, String hash, boolean admin) implements Serializable {
        String code() { return "MEM-" + id; }
    }

    /** type: vehicle, service, part or fuel. qty = litres or number of parts. */
    record Entry(int id, int userId, String type, String vehicle, LocalDate date, String title,
                 double qty, double cost, int odometer, boolean done) implements Serializable {
        Entry markDone() {
            return new Entry(id, userId, type, vehicle, LocalDate.now(), title, qty, cost, odometer, true);
        }
    }

    record Feedback(String from, LocalDate date, int rating, String text) implements Serializable {}
}
