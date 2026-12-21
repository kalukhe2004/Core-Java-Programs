package java_input;
import java.util.Scanner;

public class if_else {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.print("Enter name ...");

    String str = sc.next();

    if(str.length() < 5){
        System.err.println("Invalid Name...");
    }
    if(str.length() >= 5){
        System.out.println("Valid name.." + str);
    }
    
    System.out.println("Enter password ...");
    String password = sc.next();
    //int pass2 = sc.nextInt();

    if(password.length() >= 5){
        System.out.println("Valid password.." + password);
    }
    if(password.length() < 5){
        System.err.println("Invalid password.." );
    }

    }
    
}
