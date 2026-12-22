package Switch_case;
import java.util.Scanner;

public class switchcase_prgm2 {
    public static void main(String args[]){

        //value === expression
        Scanner sc = new Scanner(System.in);
        // System.out.print("Enter Grade : ");
        // char grade = sc.next().charAt(0);

        // switch(grade){
        //     case 'A':
        //         System.out.println("Excellent ");
        //     break;
            
        //     case 'B':
        //         System.out.println("Very Good ");
        //     break;
            
        //     case 'C':
        //         System.out.println("Good");
        //     break;
            
        //     case 'D':
        //         System.out.println("poor");
        //     break;
            
        //     default:
        //         System.out.println("Fail");
        // }


        System.out.print("Enter Name : ");
        String name = sc.next();

        switch(name){
            case "Akanksha":
                System.out.println("Welcome : " + name.toUpperCase());
            break;
            
            case "Ram":
                System.out.println("Welcome : " + name);
            break;
            
            case "Arya":
                System.out.println("Welcome : " + name);
            break;

            default:
                System.out.println("Unknown Name ");
        }
    }    
}
