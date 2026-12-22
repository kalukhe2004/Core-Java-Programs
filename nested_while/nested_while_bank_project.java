package nested_while;
import java.util.Scanner;

// Nested while Mini project
//1.to the attempt of pin
//2.choice of applications 

public class nested_while_bank_project {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double balance = 1500.00;
        double Withdrawamount = 0;
        int attempts = 3;
                
        while(attempts > 0){
            System.out.println("Enter Your PIN ");
            int pin = sc.nextInt();

            if(pin == 2300){
                System.out.println("PIN verified Successfully..🫰");
                // for emoji use (window + .)                
                System.out.println("=========================================================");

                System.out.println("1.Deposit Amount");
                System.out.println("2.Withdraw Amount");
                System.out.println("3.Check Bank balance");
                System.out.println("4.Exit");
                System.out.println("=========================================================");

                while(true){
                    // System.out.println("1.Deposit Amount");
                    // System.out.println("2.Withdraw Amount");
                    // System.out.println("3.Check Bank balance");
                    // System.out.println("4.Exit");
                    
                    System.out.print("Enter your choice : ");
                    int choice = sc.nextInt();

                if(choice == 1){                    
                    System.out.println("Enter deposit amount : ");
                    int amount = sc.nextInt();
                    if(amount >0){
                    balance += amount;
                    System.out.println("Deposit Successfull");
                    System.out.println("After Deposit bank balance : " + balance); 
                    System.out.println("=========================================================");                  
                    }else{
                    System.out.println("Invalid Amount ");
                    }
                }
                else if(choice == 2){
                System.out.print("Enter Withdraw amount : ");
                Withdrawamount = sc.nextInt();

                if(Withdrawamount > 0){ 

                    if(Withdrawamount <= balance){                                            
                    Withdrawamount =-balance;
                    System.out.println("Amount After withdraw : " + balance);
                    System.out.println("=========================================================");
                    }
                    else{
                    System.out.println("Insufficient balance...");
                    }
                }                
                else{
                    System.out.println("Invalid Amount ...Amount rquired greater than Zero.");
                } 
                }
                else if(choice == 3){                    
                    System.out.println("Your current Balance = " + balance);
                    System.out.println("=========================================================");
                }
                else if(choice == 4){
                    System.out.println("Thank you visit Again..");
                    System.out.println("=========================================================");
                    break;
                }
                }
                break;                            
            }else{
                System.out.println("Incorrect Pin.. ");
                attempts--;
                System.out.println("Attempts Left.." + attempts);
                System.out.println("=========================================================");
                if(attempts == 0){
                    System.out.println("Account block...Due to multiple wrong attempts...");
                }
            }            
        }
    }
}    

