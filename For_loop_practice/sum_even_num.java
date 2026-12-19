package For_loop_practice;

public class sum_even_num {
    public static void main(String args[]){
        //Write a program to calculate the sum of all even numbers between 1 and 20.
        int sum = 0;
        for(int i=1;i<=20;i++){
            if(i % 2 == 0){
               sum = sum +i;               
            }            
        }
        System.out.println("Sum of even number : " + sum);
    }
    
}
