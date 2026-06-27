public class PrimeNumber {
    public static Boolean isPrime(int number) {

        if (number <= 1) {
            return false;
        }

        for (int i = 2; i < number / 2; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {
        // int number = 11;
        for (int i = 2; i <= 100; i++) {
            if (isPrime(i)) {
                System.out.println(i + " is prime");
            }
        }
       
        
    }

}