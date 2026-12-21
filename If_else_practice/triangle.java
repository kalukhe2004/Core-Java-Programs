package If_else_practice;
import java.util.Scanner;

// Accept three sides of a triangle.
//Conditions: - 
// All sides must be positive. - 
// Sum of any two sides must be greater than the third side. - 
// All three equal → Equilateral. - 
// Any two equal → Isosceles. - 
// All different → Scalene.
//Also identify whether the triangle is right-angled.

public class triangle{
    public static void main(String args []){
        Scanner sc1 = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);
        Scanner sc3 = new Scanner(System.in);

        int side1 = 0;
        int side2 = 0;
        int side3 = 0;

        System.out.print("Enter side1 :- ");
        side1 = sc1.nextInt();
       // System.out.println(side1);

        System.out.print("Enter side2 :- ");
        side2 = sc2.nextInt();
       // System.out.println(side2);

        System.out.print("Enter side3 :- ");
        side3 = sc3.nextInt();
        //System.out.println(side3);

        
        if (side1 <= 0 || side2 <= 0 || side3 <= 0){
            System.out.println("Invalid side..!");        
        }
        else if(side1 + side2 <= side3 || side2 + side3 <= side1 || side1 + side3 <= side2){
            System.out.println("Invalid triangle ...!!");
        }
        else{
            if(side1 == side2 && side2 ==side3 ){
                System.out.println("It's Equilateral Triangle..");
            }else if(side1 == side2 || side2 == side3 || side1 == side3){
                System.out.println("It's Isosceles Triangle..");
            }else{
                System.out.println("It's Scalene Triangle..");
            }
            int x = side1 *side1;
            int y = side2 *side2;
            int z = side3 *side3;

            if(x+y==z || y+z==x || x+z==y){
                System.out.println("It's Right Angle Trianle..");
            }            
        }
    }    
}
