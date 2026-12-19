package For_loop_practice;

public class two_num_divi {
    //Write a Java program to print all numbers between 1 and 100 that are divisible by both 3 and 5.
    public static void main(String args[]){
        for(int i=1;i<=100;i++){
            if(i%3==0 && i%5==0){
                System.out.println(i);
            }
        }
    }
    
}
