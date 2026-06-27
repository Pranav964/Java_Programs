// This program computes the Fibonacci number for a given n using recursion.
public class Fibonacci {
    public static int fibonacci(int n) {
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }
    public static void main(String[] args) {
        int n = 10; // Change this value to compute Fibonacci for different n
        System.out.println("Fibonacci of " + n + " is: " + fibonacci(n));
    }
}

//using first =0 and second = 1
//public class Fibonaccii {
//     public static void main(String[] args) {
//         int n = 10; // Change this value to compute Fibonacci for different n
//         int first = 0, second = 1;
//         System.out.print("Fibonacci series up to " + n + ": ");
//         for (int i = 0; i < n; i++) {
//             System.out.print(first + " ");
//             int next = first + second;
//             first = second;
//             second = next;
//         }
//     }
// }