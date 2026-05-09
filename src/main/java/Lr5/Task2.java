package Lr5;

import java.util.Arrays;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList(
                "java", "code", "java", "oop", "stream", "code"
        );

        long count = words.stream()
                .distinct()
                .count();

        System.out.println(count);
    }
}
