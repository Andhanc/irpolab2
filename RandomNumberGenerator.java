import java.util.Random;
import java.util.Arrays;

public class RandomNumberGenerator {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println("Генератор случайных чисел");
        System.out.println("5 случайных чисел от 1 до 100:");
        
        int[] numbers = new int[5];
        for (int i = 0; i < 5; i++) {
            numbers[i] = random.nextInt(100) + 1;
            System.out.println((i + 1) + ": " + numbers[i]);
        }
        
        // Добавлена сортировка в ветке feature
        Arrays.sort(numbers);
        System.out.println("\nОтсортированные числа:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println((i + 1) + ": " + numbers[i]);
        }
    }
}

