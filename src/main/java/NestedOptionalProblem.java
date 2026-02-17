import java.util.Optional;

public class NestedOptionalProblem {
    public static void main(String[] args) {
        Optional<User> user = findUser("john_doe");

        // Using map creates Optional<Optional<String>>
        Optional<Optional<String>> nestedEmail = user.map(u -> u.getEmail());

        // Now you're stuck with nested Optionals
        System.out.println("Nested structure: " + nestedEmail);

        // Unwrapping requires ugly manual work
        if (nestedEmail.isPresent()) {
            Optional<String> innerOptional = nestedEmail.get();
            if (innerOptional.isPresent()) {
                System.out.println("Email: " + innerOptional.get());
            }
        }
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
            // Email might not exist
            return username.equals("john_doe")
                    ? Optional.of("john@example.com")
                    : Optional.empty();
        }
    }
}