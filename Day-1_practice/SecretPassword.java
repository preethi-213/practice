import java.util.Scanner;

public class SecretPassword {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String secretPassword = "bounteous";  
        String userInput;

        do {
            System.out.print("Enter the password: ");
            userInput = sc.nextLine();

            if (!userInput.equals(secretPassword)) {
                System.out.println("Incorrect password. Try again!");
            }

        } while (!userInput.equals(secretPassword));

        System.out.println("Access Granted");

        sc.close();
    }
}
