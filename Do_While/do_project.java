package Do_While;
import java.util.Scanner;

public class do_project {
    public void main(String args[]){

        Scanner sc = new Scanner(System.in);

        double balance = 2000.0;
        double withdrawamount = 0;
        int pin = 0;
        boolean x = false;
        int attempt = 3;
        
    do{
            System.out.print("Enter your pin ");
            pin = sc.nextInt();

        if(pin == 2004){
                System.out.println("Verified pin successful..");

        do{
            System.out.println("1.Deposit amount ");
            System.out.println("2.Withdraw amount ");
            System.out.println("3.chaeck balance ");
            System.out.println("4.Exit ");

            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();
            
            if(choice == 1){
                System.out.print("Enter depoist amount = ");
                double amount = sc.nextDouble();
                if(amount > 0){
                    balance += amount;
                    System.out.println("Amount after deposit = " +  balance);

                }else{
                    System.out.println("Invalid amount...");
                }
            }else if(choice == 2){

                System.out.println("Enter withdraw amount ");
                withdrawamount = sc.nextInt();
                if(withdrawamount <= balance){
                    balance -= withdrawamount;
                    System.out.println("Balance After withdrawing amount : " + balance);
                }else{
                    System.out.println("Insfficient Balance..");
                }

            }else if(choice == 3){
                System.out.println("Balance = " + balance);
            }
            else{
                System.out.println("Thank you for visiting...");
                x=true;
            }       
        }while(true);
        }  
        attempt--;      
    }    
    while(attempt > 0);        
    }
    }    

