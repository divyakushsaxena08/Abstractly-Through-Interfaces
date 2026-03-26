class DataProcessor {

    public static void processData(Object obj) {

        if (obj instanceof SensitiveData) {
            System.out.println("🔐 Encrypting sensitive data...");
        } else {
            System.out.println("📂 Processing normal data...");
        }
    }
}