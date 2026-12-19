package For_loop_practice;

public class sum_of_even_odd_num {
    //Write a program to calculate the sum of all odd numbers between 1 and 50.
    public static void main(String args[]){
        int sum = 0;
        for(int i=1;i<=50;i++){
            if(i%2 != 0){
                sum = sum +i;
            }
        }
        System.out.println(sum); // 625

        // Write a program to count how many even and odd numbers exist between 1 and 100.
        // int evencount = 0;
        // int oddcount = 0;

        // for(int i=1;i<=100;i++){
        //     if(i%2 == 0){
        //         evencount++;
        //     }else{
        //         oddcount++;
        //     }
        // }
        // System.out.println(evencount);
        // System.out.println(oddcount);

    }    
}
