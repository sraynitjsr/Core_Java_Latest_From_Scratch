public class MyPrimitiveInPatterns {

    public static void main(String[] args) {

        // 1. Primitive pattern matching with switch
        System.out.println("=== Primitive Switch ===");

        System.out.println(classify(100));
        System.out.println(classify(-50));
        System.out.println(classify(0));
        System.out.println(classify(25.5));
        System.out.println(classify("Java"));

        // 2. Primitive instanceof pattern matching
        System.out.println("\n=== Primitive instanceof ===");

        Object value = 100;

        if (value instanceof int number) {
            System.out.println("Integer value: " + number);
        }

        // 3. Multiple primitive types
        System.out.println("\n=== Multiple Types ===");

        System.out.println(checkValue(10));
        System.out.println(checkValue(10.5));
        System.out.println(checkValue(10L));
        System.out.println(checkValue("Hello"));

        // 4. Primitive type guards
        System.out.println("\n=== Range Checking ===");

        System.out.println(checkRange(100));
        System.out.println(checkRange(-10));
        System.out.println(checkRange(0));
    }

    // Primitive patterns in switch
    static String classify(Object value) {

        return switch (value) {
            case int i when i > 0 ->
                    "Positive integer: " + i;

            case int i when i < 0 ->
                    "Negative integer: " + i;

            case int i ->
                    "Zero";

            case double d ->
                    "Double value: " + d;

            default ->
                    "Other type";
        };
    }

    // Multiple primitive patterns
    static String checkValue(Object value) {

        return switch (value) {
            case int i ->
                    "Integer: " + i;

            case long l ->
                    "Long: " + l;

            case double d ->
                    "Double: " + d;

            default ->
                    "Unknown type";
        };
    }

    // Primitive pattern with conditions
    static String checkRange(Object value) {

        return switch (value) {
            case int i when i >= 1 && i <= 100 ->
                    "Within range";

            case int i when i > 100 ->
                    "Above range";

            case int i ->
                    "Below range";

            default ->
                    "Not an integer";
        };
    }
}
