package nested_while;
import java.util.Scanner;

// Ecommerece application
public class nested_while_shopping_app {        
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        String mobile = "";
        double price = 0.0;
        int attempt = 3;
        boolean value = false;
    
        System.out.println("WELCOME...TO YOUR SHOPPING APPLICATION✨....");
        while(attempt > 0){ 
            System.out.println("Enter your login credentials!");
            // String username = sc.next();  
            // it give error to username why find it and solve issue

            int pin = sc.nextInt();

            if(pin == 1111){
                System.out.println("Your are login successfully..");  

            while(true){

            System.out.println("1.vivo (15k) ");
            System.out.println("2.Iphone (120k) ");
            System.out.println("3.Samsung (45k) ");
            System.out.println("4.Reno (65k) ");
            System.out.println("5.Exit ");

            System.out.print("which mobile you want to purchase : ");
            int choice = sc.nextInt();

            if(choice == 1){
                System.out.println("You selected vivo...");
                mobile = "Vivo";
                price = 15000;
                System.out.println("you purchase is successfully completed...");

            }else if(choice == 2){
                System.out.println("You selected Iphone...");
                mobile = "Iphone";
                price = 120000;
                System.out.println("You purchase is successfully completed..");
            }
            else if(choice == 3){
                System.out.println("You selected Samsung...");
                mobile = "Samsung";
                price = 45000;
                System.out.println("You purchase is successfully completed...");
            }
            else if(choice == 4){
                System.out.println("You selected Reno...");
                mobile = "Reno";
                price = 65000;
                System.out.println("You purchase is successfully completed ...");
            }
            else if(choice == 5){
                System.out.println("Thank You Vist Again");
                value = true;
                break;
            }
            else{
                System.out.println("Invalid choice");
            }
        }
        }
        else{
            System.out.println("Invalid PIN !!");
            attempt--;
            System.out.println("Attempt left.." + attempt);
            if(attempt == 0){
                System.out.println("You try incorrect PIN multiple Time ...try after some time ");
            }
        }
        if(value == true){
        System.out.println("============== RECIEPT ================");
        System.out.println("Mobile Name : " + mobile);
        System.out.println("price       : " + price);
        }

        }
    }    
}
