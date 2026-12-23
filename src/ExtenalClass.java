import java.util.Arrays;

public class ExtenalClass {

    public static void main(String[] args) {

        class PrimeArrayFinder {
            public static void main(String[] args) {
                // Define an array with sample integers
                int[] numbers = {2, 4, 7, 10, 13, 15, 19, 23, 24, 29};

                System.out.print("Prime numbers in the array: ");

                // Loop through the array and check each element
                for (int num : numbers)
                {
                    if (isPrime(num)) System.out.print(num + " ");
                }
            }





        }}

    private static boolean isPrime(int num) {

        return false;
    }
}
