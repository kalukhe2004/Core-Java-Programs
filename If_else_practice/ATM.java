package If_else_practice;
import java.util.*;

public class ATM {
    public static void main(String args []){
        //Create an ATM withdrawal program.
        //Conditions: 
        // 1. Account balance must be greater than zero. 
        // 2. Withdrawal amount must be positive. 
        // 3. Withdrawal amount must be a multiple of 100. 
        // 4. Withdrawal amount must not exceed account balance. 
        // 5. Minimum remaining balance must be ₹500. 
        // 6. Maximum withdrawal per transaction is ₹25,000. 
        // Display an appropriate message for every failure condition

        Scanner sc = new Scanner(System.in);
        double withdrawal = 0;
        double balance = 20000;
      
        System.out.print("Enter withdrawal amount = ");
        withdrawal = sc.nextDouble();

        if(balance <= 0 ){
            System.out.println("Insufficient balance ...!S");
        }
        else if(withdrawal <= 0){
            System.out.println("Invalid withdrawal amount..!");
        }
        else if(withdrawal % 100 != 0){
            System.out.println("Amount must be multiple by 100..");
        }
        else if(withdrawal > 25000){
            System.out.println("Maximum withdraw limit is 25000 ..!");
        }
        else if(withdrawal > balance){
            System.out.println("Insufficient balance..!");
        } 
        else if(balance - withdrawal < 500){
            System.out.println("minimum balance 500rs required..!");
        }
        else{                   
                balance -= withdrawal;
                System.out.println("Withdrwal Successful...");
                System.out.println("Reamining balance rs = " + balance);
        }        
                
            
        





    }
    
}
