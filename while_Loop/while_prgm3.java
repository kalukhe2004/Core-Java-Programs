package while_Loop;
import java.util.Scanner;

public class while_prgm3 {
    public static void main(String args[]){

        int attemps = 3;
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter pin : ");

        int pin = sc.nextInt();
        
        // while(true){
        //     if(pin==1200){
        //         System.out.println("Pin verified succes.");
        //         break;
        //     }else{
        //         System.out.println("pin is incorrect");  // It's give to many attemps
        //         System.out.println("Try Again");
        //         pin = sc.nextInt();
        //     }
        // }

        while(attemps>=0){
            if(pin==1200){
                System.out.println("Pin verified succes.");
                break;
            }else{
                attemps -=1;
                System.out.println("pin is incorrect attemps left = " + attemps);
                System.out.println("Try Again");
                pin = sc.nextInt();
            }
        }
        if(attemps == 1){
            System.out.println("Account Block due incorrect pin many time..");
        }
    }    
}
