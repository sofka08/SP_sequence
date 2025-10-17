import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = 1000;
        int[] numbers = new int[n];
        Random ran = new Random();
        int min = 10000;
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = ran.nextInt(1, 10000);
            if (numbers[i] < min) min = numbers[i];
        }

        int pairs = 0;
        int maxSum = 0;
        for (int i = 0; i < n - 1; i++) {
            if (numbers[i] % 16 == min || numbers[i + 1] % 16 == min) {
                pairs++;
                if (numbers[i] + numbers[i + 1] > maxSum) {
                    maxSum = numbers[i] + numbers[i + 1];
                }
            }
        }

        System.out.println("Количество пар: " + pairs);
        System.out.println("Максимальная сумма: " + maxSum);
    }
}
