package control_stetment;
import java.util.*;

public class if_else_bank_project {
    public static void main(String args[]){

        // concept use is else_if , nested if_else, 
        // BANKING APPLICATION ...

        Scanner sc = new Scanner(System.in); 
        double bankbalance = 2000.00;
        int dbpin = 1200;
        
        System.out.println("Welcome to Banking Application..");        
        System.out.print("Enter pin = ");        
        int pin = sc.nextInt();
    
    if(dbpin == pin){

        System.out.println("1.check Balance");
        System.out.println("2.Deposite Balance");
        System.out.println("3.withdraw Amount");
        System.out.println("4.Exit");
        System.out.println("Enter choice in 1-4 ..");

        int choice = sc.nextInt();    
        if(choice == 1){
            System.out.println("Your current account balance = " + bankbalance);
        }
        else if(choice == 2){
            System.out.println("Enter Deposite amount..");
            double amount = sc.nextDouble();
            if (amount > 0){
                bankbalance += amount;
                System.out.println("Deposite Successfully..");
                System.out.println("After deposite the amount is = " + bankbalance);
            }
            else{
                System.out.println("Invalid amount..");
            }
        }
        else if(choice == 3){
            System.out.println("Enter Withdraw Amount = ");
            double withdraw = sc.nextDouble();
            if(withdraw > 0){ // withdraw amount should be positive.

            if(withdraw < bankbalance){ // amount less than bankbalance.
                bankbalance -= withdraw;
                System.out.println("Withdraw amount successfully..");
                System.out.println("After withdrawing the amount is = " + bankbalance);
            }
            else{
                System.out.println("Insufficient Fund..");
            }
        }
        }
        else if(choice == 4){
            System.out.println("Thank you for visiting ...");
        }  
        else{
            System.out.println("Invalid Choice ");
        }  
    }else{
        System.out.println("Invalid pin ..");
    }
    
    }
    
}

    

