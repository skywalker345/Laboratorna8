public class Main {
    public static void main(String[] args) {
        System.out.println("1. Min positive (очікуємо 2): " + AlgorithmUtils.findMinPositive(new int[]{15, 4, 8, 2, 19}));
        System.out.println("1. Min negative test (очікуємо -1): " + AlgorithmUtils.findMinPositive(new int[]{10, -5, 3}));

        System.out.println("2. Sum negative (очікуємо -17): " + AlgorithmUtils.sumNegativeArray(new int[]{-2, -5, -10}));
        System.out.println("2. Sum negative test (очікуємо 0): " + AlgorithmUtils.sumNegativeArray(new int[]{-4, 5, -1}));

        System.out.println("3. Fibonacci(6) (очікуємо 8): " + AlgorithmUtils.fibonacci(6));
        System.out.println("3. Fibonacci(-3) (очікуємо -1): " + AlgorithmUtils.fibonacci(-3));

        System.out.println("4. Current (очікуємо 3.0): " + AlgorithmUtils.calculateCurrent(12.0, 4.0));
        System.out.println("4. Current zero R (очікуємо NaN): " + AlgorithmUtils.calculateCurrent(12.0, 0.0));
    }
}

class AlgorithmUtils {
    public static int findMinPositive(int[] array) {
        if (array == null || array.length == 0) return -1;
        int min = Integer.MAX_VALUE;
        for (int item : array) {
            if (item <= 0) return -1;
            if (item < min) min = item;
        }
        return min;
    }

    public static int sumNegativeArray(int[] array) {
        if (array == null || array.length == 0) return 0;
        int sum = 0;
        for (int item : array) {
            if (item >= 0) return 0;
            sum += item;
        }
        return sum;
    }

    public static long fibonacci(int n) {
        if (n < 0) return -1;
        if (n == 0) return 0;
        if (n == 1) return 1;
        long prev = 0, curr = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static double calculateCurrent(double voltage, double resistance) {
        if (resistance <= 0 || voltage < 0) return Double.NaN;
        return voltage / resistance;
    }
}
