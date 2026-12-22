package For_loop_practice;

public class prime_num {
    //Print all prime numbers between 1 and 100

    public static void main(String[] args) {

        for(int num = 2; num <= 100; num++) {
            int count = 0;
            for(int i = 1; i <= num; i++) {
                if(num % i == 0) {
                    count++;
                }
            }
            if(count == 2) {
                System.out.println(num);
            }
        }
    }    
}
