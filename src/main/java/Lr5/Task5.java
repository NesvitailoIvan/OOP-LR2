package Lr5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Task5 {
    public static void main(String[] args) {
        List<StudentGrade> students = Arrays.asList(
                new StudentGrade("Ivan", "519", 80.0),
                new StudentGrade("Anna", "519", 85.0),
                new StudentGrade("Oleg", "529", 91.0),
                new StudentGrade("Maria", "529", 95.0),
                new StudentGrade("Petro", "529ст", 88.0),
                new StudentGrade("Olena", "529ст", 97.0),
                new StudentGrade("Max", "525", 76.0),
                new StudentGrade("Kate", "526", 89.0)
        );

        Optional<StudentGrade> best = students.stream()
                .filter(s -> s.group.equals("529") || s.group.equals("529ст"))
                .max(Comparator.comparing(s -> s.avrGrade));

        best.ifPresent(System.out::println);
    }
}
