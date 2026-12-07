public class MyThreadComparison {

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("Java Version: "
                + Runtime.version());

        System.out.println("\n--- PLATFORM THREAD ---");

        Thread platformThread = Thread.ofPlatform()
                .name("platform-worker")
                .start(() -> {
                    printThreadInfo();
                });

        System.out.println("\n--- VIRTUAL THREAD ---");

        Thread virtualThread = Thread.ofVirtual()
                .name("virtual-worker")
                .start(() -> {
                    printThreadInfo();
                });

        // Wait for both threads to finish
        platformThread.join();
        virtualThread.join();

        System.out.println("\n--- THREAD COMPARISON ---");

        System.out.println(
                "Platform thread? "
                + platformThread.isVirtual()
        );

        System.out.println(
                "Virtual thread? "
                + virtualThread.isVirtual()
        );

        System.out.println("\nBoth threads completed!");
    }

    static void printThreadInfo() {

        Thread current = Thread.currentThread();

        System.out.println("Thread Name: "
                + current.getName());

        System.out.println("Thread ID: "
                + current.threadId());

        System.out.println("Is Virtual: "
                + current.isVirtual());

        System.out.println("Thread State: "
                + current.getState());

        System.out.println("----------------------");
    }
}
