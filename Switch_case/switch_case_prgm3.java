package Switch_case;
import java.util.Scanner;

public class switch_case_prgm3 {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter charactor : ");

        char charactor = sc.next().charAt(0);
        switch (charactor){
            case 'a','e','i','o','u','A','E','I','O','U':
                System.out.println("Vowels");
            break;    
            default:
                System.out.println("Consonent");    
        }
    }
    
}
