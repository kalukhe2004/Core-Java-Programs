package Continue;

public class continue_program3 {
    public static void main(String args[]){

        int num [] = new int [5];

        num[0] = 300;
        num[1] = 377;
        num[2] = 450;
        num[3] = 300;
        num[4] = 299;

        // for(int i=0;i<5;i++){
        //     System.out.println(num[i]);
        // }

        // for each loop
        // for(int i : num){
        //     System.out.println(i);
        // }

        for(int i=0;i<5;i++){
            if(num[i] % 2 != 0){
                continue; // using continue we can skipped the odd numbers
            }
            System.out.println(num[i]);
        }

        // 2.code
        // num[0] = 300;
        // num[1] = -7;
        // num[2] = 450;
        // num[3] = 300;
        // num[4] = -90;

        // for(int i=0;i<5;i++){
        //     if(num[i] < 0){
        //         continue; // skipped the Negetive numbers
        //     }
        //     System.out.println(num[i]);
        // }
    }    
}
