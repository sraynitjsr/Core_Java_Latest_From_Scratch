import java.util.List;
import java.util.stream.Gatherers;

public class MyStreamGatherers {

    public static void main(String[] args) {

        List<Integer> numbers =
                List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        // 1. Fixed-size windows
        System.out.println("Fixed Windows:");

        numbers.stream()
                .gather(Gatherers.windowFixed(3))
                .forEach(System.out::println);

        // 2. Sliding windows
        System.out.println("\nSliding Windows:");

        numbers.stream()
                .gather(Gatherers.windowSliding(3))
                .forEach(System.out::println);

        // 3. Running accumulation (scan)
        System.out.println("\nRunning Sum:");

        numbers.stream()
                .gather(Gatherers.scan(
                        () -> 0,
                        Integer::sum
                ))
                .forEach(System.out::println);

        // 4. Concurrent mapping
        System.out.println("\nConcurrent Mapping:");

        List<String> results = numbers.stream()
                .gather(Gatherers.mapConcurrent(
                        3,
                        n -> "Processed: " + n
                ))
                .toList();

        results.forEach(System.out::println);
    }
}
