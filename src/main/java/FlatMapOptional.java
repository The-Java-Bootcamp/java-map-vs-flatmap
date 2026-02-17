import java.util.Optional;

public class FlatMapOptional {
    public static void main(String[] args) {
        Optional<User> user = findUser("john_doe");

        // flatMap keeps it as Optional<String>, not Optional<Optional<String>>
        Optional<String> email = user.flatMap(u -> u.getEmail());

        email.ifPresentOrElse(
                e -> System.out.println("Email: " + e),
                () -> System.out.println("No email found")
        );

        // Test with user who has no email
        Optional<User> noEmailUser = findUser("jane_doe");
        Optional<String> noEmail = noEmailUser.flatMap(u -> u.getEmail());

        noEmail.ifPresentOrElse(
                e -> System.out.println("Email: " + e),
                () -> System.out.println("No email found")
        );
    }

    private static Optional<User> findUser(String username) {
        return Optional.of(new User(username));
    }

    static class User {
        private final String username;

        User(String username) {
            this.username = username;
        }

        Optional<String> getEmail() {
            return username.equals("john_doe")
                    ? Optional.of("john@example.com")
                    : Optional.empty();
        }
    }
}