package java_input;
import java.util.*;
public class if_real_ex {
    
    // Random OTP
    public static void main(String args[]){

        // double otp = (Math.random() * 10); 
        // System.out.println(otp);  // it give double value 
    
        // int otp = (int)(Math.random() * 10); 
        // System.out.println(otp);

        int otp = (int)(Math.random() * 100000); 
        System.out.println(otp);

        Scanner sc = new Scanner(System.in);
        System.out.println("Your OTP : " + otp);

        System.out.print("Please Enter OTP...");
        int userotp = sc.nextInt();
        if(userotp == otp){
            System.out.println("Login Successful ...");            
        }
        if(userotp != otp){
            System.out.println("Login Failed ...");
        }


    }    
}
