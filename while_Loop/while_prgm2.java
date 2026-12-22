package while_Loop;
import java.util.Scanner;
  
public class while_prgm2 {
    public static void main(String args[]){
    // Scanner sc = new Scanner(System.in); 
    // System.out.println("Enter number...");

    // int num = sc.nextInt();
   
    // while(num != 0){
    //     if(num < 0){
    //         System.out.println("Invalid Number..");
    //         System.out.println("please enter number again");
    //         num = sc.nextInt();
    //     }else{
    //         System.out.println("Number is Valid : " + num); // infinte loop
    //         break; // forcefully stop loop
    //                //loop stop only
    //         //return; // it stop main method  // bad practice      
    //     }       
    // }
    // System.out.println("coding..");

    // stop coding without using break 

    boolean x = true;
    int num =1;
    while(x){
        System.out.println("Have A Good Day..!");
        num++;
        
        if(num ==10){
            x = false;
        }
    }

    // while(false){
    //     System.out.println("Hello");  // compilation error
    // }


}

}
