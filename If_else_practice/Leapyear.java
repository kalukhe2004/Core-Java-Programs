package If_else_practice;
import java.util.*;

//Write a Java program to check whether a given year is a leap year.

    //Rules :- 
    //Divisible by 400 → Leap year.
    //Divisible by 100 but not 400 → Not a leap year. 
    //Divisible by 4 but not 100 → Leap year.
    //Otherwise → Not a leap year. 
    //Also reject invalid years (year must be positive).

public class Leapyear {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Year : ");       
        int year = sc.nextInt();
        System.out.println(year);

        if(year < 0){
            System.out.println("Invalid year..!");
        }
        else if(year % 400 == 0){
            System.out.println("It's a Leap Year..");
        }
        else if(year % 100 == 0){
            System.out.println("It's Not Leap Year..!");
        }
        else if(year % 4 == 0 ){
            System.out.println("It's Leap year..");
        }
        else{
            System.out.println("Not a Leap Year..!");
        }

    }
    
}
