import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {

            long factorial = 1;
            int i = num;

            while (i >= 1) {
                factorial *= i;
                System.out.print(i);

                if (i > 1) {
                    System.out.print(" * ");
                }
                i--;
            }

            System.out.println(" = " + factorial);
        }
        sc.close();
    }
}

