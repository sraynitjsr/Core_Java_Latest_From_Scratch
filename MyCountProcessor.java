import java.util.concurrent.*;

public class MyCountProcessor {

    public static void main(String[] args) {

        int cores = Runtime.getRuntime()
                           .availableProcessors();

        ExecutorService executor =
            Executors.newFixedThreadPool(cores);

        for (int i = 0; i < 10000; i++) {

            executor.submit(() -> {
                processTask();
            });
        }

        executor.shutdown();
    }

    static void processTask() {
        System.out.println("Count Proc");
    }
}
