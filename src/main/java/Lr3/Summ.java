package Lr3;

public class Summ {
    public static void main(String[] args) {

        int[] numbers = {3, -5, -2, 4, -8, 0};
        int sum = 0;

        for (int number : numbers) {
            if (number < 0 && number % 2 == 0) {
                sum += number;
            }
        }

        System.out.println("Sum of negative even elements: " + sum);
    }
}
