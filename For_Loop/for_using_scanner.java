package For_Loop;
import java.util.Scanner;

public class for_using_scanner {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        //int num =0;
        int num = sc.nextInt();

        for(int i =1;i<=10;i++){
            System.out.println(num + " * " + i + " = " + num * i);
        }
    }    
}
