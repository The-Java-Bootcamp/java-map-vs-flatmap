import java.util.Optional;
import java.util.stream.Stream;

public class ChoosingTheRightMethod {
    public static void main(String[] args) {
        // Scenario 1: Function returns plain value -> use map()
        Optional<String> input = Optional.of("text");
        Optional<Integer> length = input.map(String::length);
        System.out.println("Length: " + length.orElse(0));

        // Scenario 2: Function returns Optional -> use flatMap()
        Optional<String> userId = Optional.of("user123");
        Optional<String> email = userId.flatMap(ChoosingTheRightMethod::lookupEmail);
        System.out.println("Email: " + email.orElse("not found"));

        // Scenario 3: Stream transformation returns single value -> use map()
        Stream<String> names = Stream.of("Alice", "Bob", "Charlie");
        Stream<Integer> nameLengths = names.map(String::length);
        System.out.println("Name lengths:");
        nameLengths.forEach(System.out::println);

        // Scenario 4: Stream transformation returns Stream -> use flatMap()
        Stream<int[]> arrays = Stream.of(
                new int[]{1, 2, 3},
                new int[]{4, 5},
                new int[]{6, 7, 8, 9}
        );
        Stream<Integer> allNumbers = arrays.flatMap(arr ->
                java.util.Arrays.stream(arr).boxed()
        );
        System.out.println("All numbers:");
        allNumbers.forEach(System.out::println);
    }

    private static Optional<String> lookupEmail(String userId) {
        return userId.equals("user123")
                ? Optional.of("user@example.com")
                : Optional.empty();
    }
}