import java.util.Optional;
import java.util.stream.Stream;

public class MapBasics {
    public static void main(String[] args) {
        // With Optional
        Optional<String> name = Optional.of("alice");
        Optional<String> uppercase = name.map(String::toUpperCase);
        System.out.println("Uppercase: " + uppercase.orElse(""));

        // With Stream
        Stream<Integer> numbers = Stream.of(1, 2, 3, 4, 5);
        Stream<Integer> doubled = numbers.map(n -> n * 2);
        System.out.println("Doubled: ");
        doubled.forEach(System.out::println);
    }
}