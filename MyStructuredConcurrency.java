import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.ExecutionException;

public class MyStructuredConcurrency {

    static String fetchUser() throws InterruptedException {
        Thread.sleep(1000);
        return "John";
    }

    static String fetchOrders() throws InterruptedException {
        Thread.sleep(1500);
        return "Order-101, Order-102";
    }

    static String fetchPayments() throws InterruptedException {
        Thread.sleep(1200);
        return "Payment Successful";
    }

    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        try (var scope = StructuredTaskScope.open()) {

            var userTask = scope.fork(MyMain::fetchUser);
            var orderTask = scope.fork(MyMain::fetchOrders);
            var paymentTask = scope.fork(MyMain::fetchPayments);

            scope.join();

            System.out.println("User: " + userTask.get());
            System.out.println("Orders: " + orderTask.get());
            System.out.println("Payments: " + paymentTask.get());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Execution interrupted");

        } catch (ExecutionException e) {
            System.err.println("Task failed: " + e.getCause());
        }

        System.out.println(
            "Total time: " +
            (System.currentTimeMillis() - start) + " ms"
        );
    }
}
