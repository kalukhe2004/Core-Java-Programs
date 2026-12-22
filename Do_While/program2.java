package Do_While;
import java.util.Scanner;

public class program2 {
    public static void main(String args[]){

        //Scanner sc = new Scanner(System.in);

        // int num = 0;
        // do{
        //     System.out.print("Enter the number : ");            
        //     num = sc.nextInt();
        //     System.out.println("You Entered : " + num);
        // }
        // while(num>0);

        // Printing even number using do-while LOOP.
        
        int i = 1;
        do{
            if(i%2 ==0)
            System.out.println(i);
            i++;
        }
        while(i<=100);
    }
    
}
