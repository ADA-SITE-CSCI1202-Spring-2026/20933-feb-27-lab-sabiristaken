public class MathDemo {

    public static int min(int a, int b) {
        return (a <= b) ? a : b;
    }
    public static int max(int a, int b) {
        return (a >= b) ? a : b;
    }
    public static int sum(int[] args) {
        int total = 0;
        for (int num : args) {
            total += num;
        }
        return total;
    }
    public static float mean(int[] args) {
        if (args.length == 0) return 0;
        return (float) sum(args) / args.length;
    }
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    //You don’t need to write MathDemo demo = new MathDemo(); just to find a maximum value. You can simply call MathDemo.max(10, 20);
    //Since you don't need to create objects to use the methods, you save the overhead of allocating memory for those objects.
    //These methods are "pure functions"—their output depends strictly on their input parameters and they don't rely on any internal object state (like instance variables).
    //Static methods are easily accessible from any other part of your program, making them perfect for "toolkits."
}