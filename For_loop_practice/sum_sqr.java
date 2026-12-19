package For_loop_practice;

public class sum_sqr {
    //Write a program to calculate the sum of squares of numbers from 1 to 10.
    public static void main(String args[]){
        int sum = 0;
        //int num =0;

        for(int i = 0;i<=10;i++){
            //num = i*i;
            //sum = sum+num;
            sum = sum + (i*i);

        }
        System.out.println("Sum of Square : " + sum);
    }
    
}
