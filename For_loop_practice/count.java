package For_loop_practice;

public class count {
    //Write a program to count how many numbers between 1 and 30 are divisible by 3.
    public static void main(String args[]){
        int count = 0;
        for(int i = 1;i<=30;i++){
            if(i%3 ==0){
                count++;
            }
        }
        System.out.println("Count of divisible number: " + count);        
    }    
}
