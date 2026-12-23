package Array;
import java.util.Scanner;

public class program5 {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        int num [] = new int[5];  

        System.out.println("Enter Array Element : ");

        for(int i=0;i<5;i++){
            System.out.println("Enter Elements of index : " + i);
            num[i] = sc.nextInt();                     
        }

        System.out.println("Elements in Array : ");

        for(int i=0;i<5;i++){            
            System.out.println("Element At index : " + i + " = " + num[i]);
        }


        // array index using only 1 for_loop;

        // System.out.println("Enter Array Element : ");

        // for(int i=0;i<5;i++){
        //     System.out.println("Enter Elements of index : " + i);
        //     num[i] = sc.nextInt();  
        //     System.out.println("Element At index : " + i + " = " + num[i]);                   
        // }
    }    
}
