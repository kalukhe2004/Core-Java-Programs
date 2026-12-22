package while_Loop;
import java.util.Scanner;

public class while_prgm4 {
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username := ");
        String username = sc.next();
        
        while(true){
            if(username.length()<5){
                System.out.println("Invalid username..");
                System.out.print("Please enter valid username := ");
                username = sc.next();
            }
            else{
                System.out.println("valid username := " + username);
                break;
            }
        }
    }
    
}
