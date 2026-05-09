package Lr5;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Task1 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Ivan", 19));
        students.add(new Student("Anna", 22));
        students.add(new Student("Oleg", 25));

        List<Student> filtered = students.stream()
                .filter(s -> s.age > 20)
                .collect(Collectors.toList());

        filtered.forEach(System.out::println);
    }
}
