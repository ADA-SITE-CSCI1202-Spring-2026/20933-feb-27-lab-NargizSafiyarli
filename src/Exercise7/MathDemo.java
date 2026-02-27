package Exercise7;

public class MathDemo {
    public static int min(int a, int b) {
        return (a < b) ? a : b;
    }
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }
    public static int sum(int[] args) {
        int total = 0;
        for (int num : args) {
            total += num;
        }
        return total;
    }
    public static float mean(int[] args) {
        if (args == null || args.length == 0) {
            throw new IllegalArgumentException("Array is null or empty");
        }
        return (float) sum(args) / args.length;
    }
    public static int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative number error");
        }
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    //The answer of F:With using static method we can call our function without creating an object,and because it does not create object, it also saves the memory
}
