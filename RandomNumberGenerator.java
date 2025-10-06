import java.util.Random;
import java.util.Arrays;

public class RandomNumberGenerator {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println("=== Генератор случайных чисел ===");
        System.out.println("Экспериментальная версия v2.0");
        System.out.println("5 случайных чисел от 1 до 100:");
        
        int[] numbers = new int[5];
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            numbers[i] = random.nextInt(100) + 1;
            System.out.println((i + 1) + ": " + numbers[i]);
            sum += numbers[i];
        }
        
        // Добавлена статистика в ветке main
        double average = sum / 5.0;
        System.out.println("\nСреднее значение: " + average);
        
        // Добавлено нахождение мин/макс в main
        int min = numbers[0];
        int max = numbers[0];
        for (int num : numbers) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        System.out.println("Минимум: " + min + ", Максимум: " + max);
        
        // Добавлена сортировка в ветке feature
        Arrays.sort(numbers);
        System.out.println("\nОтсортированные числа:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println((i + 1) + ": " + numbers[i]);
        }
        
        // Разрешен конфликт: добавлены обе функции
        // Добавлено вычисление медианы
        double median = numbers[numbers.length / 2];
        System.out.println("\nМедиана: " + median);
        
        // Добавлено вычисление суммы квадратов
        int sumSquares = 0;
        for (int num : numbers) {
            sumSquares += num * num;
        }
        System.out.println("Сумма квадратов: " + sumSquares);
    }
}
