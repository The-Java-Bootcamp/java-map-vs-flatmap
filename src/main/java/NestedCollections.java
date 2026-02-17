import java.util.List;
import java.util.stream.Stream;

public class NestedCollections {
    public static void main(String[] args) {
        List<Department> departments = List.of(
                new Department("Engineering", List.of("Alice", "Bob", "Charlie")),
                new Department("Sales", List.of("David", "Eve")),
                new Department("Marketing", List.of("Frank"))
        );

        // Get all employees across all departments
        Stream<String> allEmployees = departments.stream()
                .flatMap(dept -> dept.employees.stream());

        System.out.println("All employees:");
        allEmployees.forEach(System.out::println);
    }

    static class Department {
        final String name;
        final List<String> employees;

        Department(String name, List<String> employees) {
            this.name = name;
            this.employees = employees;
        }
    }
}