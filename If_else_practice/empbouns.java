package If_else_practice;

public class empbouns {
    public static void main(String args[]){
        //Calculate employee bonuses based on experience and performance rating.
        //10+ years	Excellent	25% 
        //5–9 years	Excellent	15% 
        //3–4 years	Excellent	10% 
        //5+ years	Good        8% 
        //Below 5 years	Good	5% 
        //Any experience Poor	0%        
        //Assume the bonus is calculated on the basic salary. Validate salary and experience.

        double salary = 40000;
        // double salary2 = 25000;
        // double salary3 = 30000;
        double  bouns = 0;
        double experience = 7;
        String performance = "Excellent"; 

        if(experience >= 10 && performance == "Excellent"){
            System.out.println("Original salary = " + salary);
            bouns = salary * 0.25;
        }

        else if(experience >= 5 && performance == "Excellent" ){
            System.out.println("original salary = " + salary);
            bouns = salary * 0.15;         
        }

        else if(experience >= 3 && performance == "Excellent"){
            System.out.println("Original salary = " + salary);
            bouns = salary * 0.1;          
        }

        else if(experience >= 5 && performance == "Good"){
            System.out.println("Original salary = " + salary);
            bouns = salary * 0.08;                   
        }

        else if(experience < 5 && performance == "Good"){
            System.out.println("Original salary = " + salary);
            bouns = salary * 0.05;                              
        }

        else if(experience > 0 && performance == "poor"){
            System.out.println("No Bouns Apply");
        }

        System.out.println("Bonus = " + bouns);
        salary += bouns; 
        System.out.println("Final salary = " + salary); 


        }

    }
    

