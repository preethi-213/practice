import java.util.*;

public class PallindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check pallindrome");
        int num = sc.nextInt();
        int original = num;
        int temp;
        String rev = "";
        while(num > 0){
            temp = num % 10;
            rev = rev + temp;
            num = num /10;
        }
        System.out.println("Reversed Number :"+ rev);
        if(Integer.parseInt(rev) == original){
            System.out.println("Number is pallindrome");
        }else{
            System.out.println("Number is not a pallindrome");
        }
        sc.close();
    }
}
