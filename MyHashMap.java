import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class MyHashMap {

    public static void main(String[] args) {

        // Create a source HashMap
        Map<Integer, String> sourceMap = new HashMap<>();

        for (int i = 1; i <= 150; i++) {
            sourceMap.put(i, "Value-" + i);
        }

        // 1. Copy using the HashMap copy constructor
        Map<Integer, String> copy1 = new HashMap<>(sourceMap);

        // 2. Copy using putAll()
        Map<Integer, String> copy2 = new HashMap<>();
        copy2.putAll(sourceMap);

        // 3. Copy from an unmodifiable HashMap wrapper
        Map<Integer, String> unmodifiableMap =
                Collections.unmodifiableMap(sourceMap);

        Map<Integer, String> copy3 =
                new HashMap<>(unmodifiableMap);

        // Display results
        System.out.println("Original Map Size: " + sourceMap.size());
        System.out.println("Copy Constructor Size: " + copy1.size());
        System.out.println("putAll() Copy Size: " + copy2.size());
        System.out.println("Unmodifiable Map Copy Size: " + copy3.size());

        // Verify copied data
        System.out.println("\nAll copies are equal: "
                + (sourceMap.equals(copy1)
                && sourceMap.equals(copy2)
                && sourceMap.equals(copy3)));

        // Verify that copies are independent
        copy1.put(151, "New Value");

        System.out.println("\nOriginal Map Size After Modification: "
                + sourceMap.size());

        System.out.println("Modified Copy Size: " + copy1.size());
    }
}
