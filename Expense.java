import java.time.LocalDate;

/** Expense view of a stored AutoCare service, part or fuel record. */
record Expense(int recordId, Category category, LocalDate date, String vehicle,
               String description, double amount) {
    static Expense fromEntry(Models.Entry entry) {
        return new Expense(entry.id(), Category.fromStorageKey(entry.type()), entry.date(),
                entry.vehicle(), entry.title(), entry.cost());
    }
}
