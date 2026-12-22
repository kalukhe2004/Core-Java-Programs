package control_stetment;
import java.util.Scanner;

public class nested_if {
    public static void main(String args[]){
        int num = 100;
        if(num >= 100){  // outer if 
            System.out.println("Outer if");

            if(num == 100){ // inner if 
                System.out.println("Inner if");
            }else{
                System.out.println("inner else");
            }

        }else{
            System.out.println("Outer else ");
        } 
        
        // Real time examples...
    
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Deposite amount = ");
        double balance = 5000.00;
        double deposit = sc.nextDouble();

        if(deposit > 0){
            balance += deposit;
            System.out.println("Deposit Sucess...");
        }else{
            System.out.println("Invalid amount...");
        }
        System.out.println(balance);

        System.out.print("Enter Withdrawal Amount = ");
        double Withdraw = sc.nextDouble();
        if(Withdraw > 0){
            System.out.println("Balance = " + balance);
            if(Withdraw <= balance){
                balance -= Withdraw;
                System.out.println("Withdraw successfully...");
                System.out.println(balance);
            }else{
                System.out.println("Insufficients balance..");
            }
        }else{
            System.out.println("Invalid amount..");
        }
        
        





    }    
}
