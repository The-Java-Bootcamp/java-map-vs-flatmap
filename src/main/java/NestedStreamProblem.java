import java.util.stream.Stream;

public class NestedStreamProblem {
    public static void main(String[] args) {
        Stream<String> sentences = Stream.of("hello world", "java programming");

        // Splitting creates Stream<Stream<String>>
        Stream<Stream<String>> nestedWords = sentences.map(s -> Stream.of(s.split(" ")));

        // Can't easily work with nested streams
        System.out.println("Nested streams - can't directly process words");
    }
}