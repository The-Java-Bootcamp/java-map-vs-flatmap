import java.util.Optional;

public class ChainedLookups {
    public static void main(String[] args) {
        String orderId = "order-12345";

        Optional<String> customerEmail = findOrder(orderId)
                .flatMap(order -> findCustomer(order.customerId))
                .flatMap(customer -> customer.getEmail());

        customerEmail.ifPresentOrElse(
                email -> System.out.println("Sending notification to: " + email),
                () -> System.out.println("Cannot send notification - email not found")
        );
    }

    private static Optional<Order> findOrder(String orderId) {
        return Optional.of(new Order(orderId, "cust-001"));
    }

    private static Optional<Customer> findCustomer(String customerId) {
        return Optional.of(new Customer(customerId, "Alice"));
    }

    static class Order {
        final String orderId;
        final String customerId;

        Order(String orderId, String customerId) {
            this.orderId = orderId;
            this.customerId = customerId;
        }
    }

    static class Customer {
        final String customerId;
        final String name;

        Customer(String customerId, String name) {
            this.customerId = customerId;
            this.name = name;
        }

        Optional<String> getEmail() {
            return Optional.of(name.toLowerCase() + "@example.com");
        }
    }
}