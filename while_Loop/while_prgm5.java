package while_Loop;
import java.util.Scanner;

// Number problem prints..
public class while_prgm5 {
    public static void main(String args[]){

        // print even number form 1to100
        // Another way to print
        // int i=2;
        // while(i<=100){
        //     System.out.println(i);
        //     i+=2;
        //}

        // print odd number from 1 to 100
        // int i=1;
        // while(i<=100){
        //     System.out.println(i);
        //     i+=2;
        //}

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number := ");
        int num = sc.nextInt();

        int i =1;
        while(i<=10){
            System.out.println(num + " * " + i + " = " + num*i );
            i++;
        }        
    }
    
}
