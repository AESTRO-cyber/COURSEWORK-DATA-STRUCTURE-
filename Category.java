/** Fixed AutoCare record categories; enum values cannot be duplicated. */
enum Category {
    VEHICLE("vehicle"), SERVICE("service"), PARTS("part"), FUEL("fuel");

    private final String storageKey;

    Category(String storageKey) {
        this.storageKey = storageKey;
    }

    String storageKey() {
        return storageKey;
    }

    static Category fromStorageKey(String key) {
        for (Category category : values())
            if (category.storageKey.equalsIgnoreCase(key))
                return category;
        throw new IllegalArgumentException("Choose a supported AutoCare category.");
    }
}
