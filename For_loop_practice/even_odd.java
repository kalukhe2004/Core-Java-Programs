package For_loop_practice;

public class even_odd {
    public static void main(String args[]){

        // Write a program to print all even numbers between 1 and 20.
        
        //1.Even number 
        // for(int i=1;i<=20;i++){
        //     if(i%2==0){
        //         System.out.println(i + "  " + "It is even number");
        //     }
        // }
        // 2. odd number 
        for(int i = 1;i<=20;i++){
            if(i%2 != 0){
                System.out.println(i + " " + "It is odd number ");
            }
        }

    }

    
}
