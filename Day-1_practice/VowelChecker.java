import java.util.*;
public class VowelChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the character :");
        String input = sc.next();
        if(input.length() == 0 || !Character.isLetter(input.charAt(0)) ){
             System.out.println("Invalid input");
        }else{
            char ch = Character.toLowerCase(input.charAt(0));

            switch(ch){
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':

                System.out.println("the character is vowel");
                break;
            }
            System.out.println("enetered character is constant");
        }

        sc.close();


    }
}
