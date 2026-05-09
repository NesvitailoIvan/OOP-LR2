package Lr5;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task4 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alex", 1L, 5000.0),
                new Employee("Maria", 2L, 6500.0),
                new Employee("John", 3L, 7000.0)
        );

        Map<Long, Employee> map = employees.stream()
                .collect(Collectors.toMap(e -> e.id, e -> e));

        map.forEach((id, emp) -> System.out.println(id + " -> " + emp));
    }
}
