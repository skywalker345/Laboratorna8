public class Main {
    public static void main(String[] args) {
        AlgorithmUtilsTest tests = new AlgorithmUtilsTest();
        int passed = 0;
        int total = 8;

        System.out.println("=== Запуск модульних тестів ===");

        try {
            tests.findMinPositive_validArray_p();
            System.out.println("[PASS] findMinPositive_validArray_p");
            passed++;

            tests.findMinPositive_containsNegativeOrNull_n();
            System.out.println("[PASS] findMinPositive_containsNegativeOrNull_n");
            passed++;

            tests.sumNegativeArray_validNegativeArray_p();
            System.out.println("[PASS] sumNegativeArray_validNegativeArray_p");
            passed++;

            tests.sumNegativeArray_containsPositiveOrEmpty_n();
            System.out.println("[PASS] sumNegativeArray_containsPositiveOrEmpty_n");
            passed++;

            tests.fibonacci_validIndex_p();
            System.out.println("[PASS] fibonacci_validIndex_p");
            passed++;

            tests.fibonacci_negativeIndex_n();
            System.out.println("[PASS] fibonacci_negativeIndex_n");
            passed++;

            tests.calculateCurrent_validValues_p();
            System.out.println("[PASS] calculateCurrent_validValues_p");
            passed++;

            tests.calculateCurrent_zeroOrNegativeResistance_n();
            System.out.println("[PASS] calculateCurrent_zeroOrNegativeResistance_n");
            passed++;

        } catch (AssertionError e) {
            System.out.println("[FAIL] " + e.getMessage());
        }

        System.out.println("===============================");
        System.out.println("Tests passed: " + passed + " of " + total);
    }
}

class AlgorithmUtils {

    public static int findMinPositive(int[] array) {
        if (array == null || array.length == 0) {
            return -1;
        }
        int min = Integer.MAX_VALUE;
        for (int item : array) {
            if (item <= 0) {
                return -1;
            }
            if (item < min) {
                min = item;
            }
        }
        return min;
    }

    public static int sumNegativeArray(int[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int item : array) {
            if (item >= 0) {
                return 0;
            }
            sum += item;
        }
        return sum;
    }

    public static long fibonacci(int n) {
        if (n < 0) {
            return -1;
        }
        if (n == 0) return 0;
        if (n == 1) return 1;

        long prev = 0;
        long curr = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static double calculateCurrent(double voltage, double resistance) {
        if (resistance <= 0 || voltage < 0) {
            return Double.NaN;
        }
        return voltage / resistance;
    }
}

class AlgorithmUtilsTest {

    // 1. Тести для findMinPositive
    public void findMinPositive_validArray_p() {
        int[] testArray = {15, 4, 8, 2, 19};
        int result = AlgorithmUtils.findMinPositive(testArray);
        Assert.assertEquals("Minimum positive element search failed", 2, result);
    }

    public void findMinPositive_containsNegativeOrNull_n() {
        int[] invalidArray = {10, -5, 3};
        Assert.assertEquals("Error -1 expected for array with negative number", -1, AlgorithmUtils.findMinPositive(invalidArray));
        Assert.assertEquals("Error -1 expected for null array", -1, AlgorithmUtils.findMinPositive(null));
    }

    public void sumNegativeArray_validNegativeArray_p() {
        int[] testArray = {-2, -5, -10};
        int result = AlgorithmUtils.sumNegativeArray(testArray);
        Assert.assertEquals("Sum of negative array failed", -17, result);
    }

    public void sumNegativeArray_containsPositiveOrEmpty_n() {
        int[] invalidArray = {-4, 5, -1};
        Assert.assertEquals("Error 0 expected when positive number present", 0, AlgorithmUtils.sumNegativeArray(invalidArray));
        Assert.assertEquals("Error 0 expected for empty array", 0, AlgorithmUtils.sumNegativeArray(new int[]{}));
    }

    public void fibonacci_validIndex_p() {
        long result = AlgorithmUtils.fibonacci(6);
        Assert.assertEquals("Fibonacci calculation failed", 8L, result);
    }

    public void fibonacci_negativeIndex_n() {
        long result = AlgorithmUtils.fibonacci(-3);
        Assert.assertEquals("Error -1 expected for negative index", -1L, result);
    }

    public void calculateCurrent_validValues_p() {
        double result = AlgorithmUtils.calculateCurrent(12.0, 4.0);
        Assert.assertEquals("Current calculation failed", 3.0, result, 0.0001);
    }

    public void calculateCurrent_zeroOrNegativeResistance_n() {
        double resultZeroR = AlgorithmUtils.calculateCurrent(12.0, 0.0);
        double resultNegR = AlgorithmUtils.calculateCurrent(12.0, -5.0);
        Assert.assertTrue("NaN expected for zero resistance", Double.isNaN(resultZeroR));
        Assert.assertTrue("NaN expected for negative resistance", Double.isNaN(resultNegR));
    }
}

class Assert {
    public static void assertEquals(String message, long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError(message + " expected:<" + expected + "> but was:<" + actual + ">");
        }
    }

    public static void assertEquals(String message, double expected, double actual, double delta) {
        if (Math.abs(expected - actual) > delta) {
            throw new AssertionError(message + " expected:<" + expected + "> but was:<" + actual + ">");
        }
    }

    public static void assertTrue(String message, boolean condition) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
