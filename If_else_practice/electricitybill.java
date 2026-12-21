package If_else_practice;

public class electricitybill {
    public static void main(String [] args){
        // Electricity bill calculator
        // Calculate an electricity bill based on units consumed.
        // 0–100	₹2 
        // 101–200	₹3 
        // 201–300	₹5 
        // Above 300 ₹7 

        // Additional conditions:
        // First 100 units are charged at ₹2. 
        // Next 100 units at ₹3. 
        // Next 100 units at ₹5. 
        // Remaining units at ₹7.  
        // If the bill exceeds ₹2,000, apply a 5% surcharge.

        int units = 400;
        double bills = 0;
        
        if(units < 0){
            System.out.println("No bill can apply");
        }
        else{
            if(units <= 100){
                bills = 100*2;
                System.out.println("Bills = " + bills);
            }
            else if(units <= 200){
                bills = (100 * 2) + ( units - 100 ) * 3 ;
                System.out.println("Bills = " + bills);
            }
            else if(units <=300){
                bills = (100*2)+(100*3)+(units -200)*5;
                System.out.println("Bills = " + bills);
            }
            else if(units > 300){
                bills = (100*2)+(100*3)+(100*5)+(units - 300)*7;
                System.out.println("Bills = " + bills);

            }
        }if(bills > 2000){
            bills = bills + (bills * 0.05);
            System.out.println("Apply surcharges : 5% ");
        }
            System.out.println("Final Bill : " + bills);
            
        }
    }
    
    

