package If_else_practice;
import  java.util.*;

public class online_shoping {
    public static void main(String[] args){
                
        //Calculate discounts based on purchase amount and membership.
        //Purchase amount	Regular member	Premium member 
        // ₹1,000–2,999	        5%	           10% 
        // ₹3,000–4,999	        10%	           15% 
        // ₹5,000+	            15%	           20% 
        // Below ₹1,000	         0%	            0% 
         
        // Display: - 
        // Original amount - 
        // Discount percentage - 
        // Discount amount - 
        // Final payable amount

       Scanner sc = new Scanner(System.in);
       Scanner sc2 = new Scanner(System.in);

       System.out.print("Enter amount : = ");
       double amount = sc.nextDouble();
       System.out.println(amount);

       System.out.println("Enter Member");
       String member = sc2.nextLine();
       System.out.println(member);

        int discounts = 0;
       
        if(amount < 0){
            System.out.println("Invalid amount");
        }
        else if(member.equals("premium")){
            if(amount >= 5000){
                discounts = 20;            
            }else if(amount >= 3000){
                discounts = 15;
            }else if(amount >= 1000){
                discounts = 10;
            }            
        }
        else if(member.equals("Regular")){
            if(amount >= 5000){
                discounts = 15;
            }else if(amount >= 3000){
                discounts = 10;
            }else if(amount >= 1000){
                discounts = 5;
            }
        }
        else{
            System.out.println("Invalid memeber");
        }

        double discounts_amount = amount * discounts /100 ;
        double Final_amount = amount - discounts_amount;

        System.out.println("original amount : = " + amount);
        System.out.println("discount : = " + discounts + "%");
        System.out.println("discountamount : = " + discounts_amount);
        System.out.println("Finalamount : = " + Final_amount);
    }
}

       


    

