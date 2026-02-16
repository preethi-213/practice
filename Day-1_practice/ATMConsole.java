import java.util.*;
public class ATMConsole {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 1000;
        
        while(true){

            System.out.println("The preference ");
            System.out.println("1 - > Check Balance");
            System.out.println("2 -> Deposit");
            System.out.println("3 -> Withdraw");
            System.out.println("4 -> Exit");

            System.out.print("Enter your preference : ");
            int prefer = sc.nextInt();
        
            switch(prefer){
            case 1 :
                System.out.println("Your account Balance : "+ balance);
                break;
            case 2:
                System.out.println("Enter the value of amount to deposit");
                int deposit = sc.nextInt();
                balance += deposit;
                System.out.println("Your account Balance : "+ balance);
                break;
            case 3:
                System.out.println("Enter the value of amount to withdraw");
                int withdraw = sc.nextInt();
                if(withdraw > balance){
                    System.out.println("Insufficient balance");
                }else{
                    balance -= withdraw;
                }
                
                System.out.println("Your account Balance : "+ balance);
                break;
            case 4:
                System.out.println("You are exited");
                return;
            default:
                System.out.println("Invalid choice ");
                break;
           
        }
        
        }
        
    }
    
}
