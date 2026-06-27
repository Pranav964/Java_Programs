public class swap {
    public static void main(String[] args) {
        int a = 5, b = 10;
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        
        // Swapping using a temporary variable
        int temp = a;
        a = b;
        b = temp;
        
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}


//without using third variable
// public class swap {
//     public static void main(String[] args) {
//         int a = 5, b = 10;
//         System.out.println("Before swapping: a = " + a + ", b = " + b);
        
//         // Swapping without using a temporary variable
//         a = a + b; // a now holds the sum of a and b
//         b = a - b; // b now holds the original value of a
//         a = a - b; // a now holds the original value of b
        
//         System.out.println("After swapping: a = " + a + ", b = " + b);
//     }
// }