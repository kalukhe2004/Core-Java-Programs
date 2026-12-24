package Array;

public class program6 {
    public static void main(String args[]){

        // int arr1 [] = {16,27,35,48,51};

        // 2nd way of writing array

        // for(int i=0;i<5;i++){
        //     System.out.println(arr1[i]);
        // }



        // print sum of all numbers
       // int arr1 [] = {10,20,30,40,50};

        // int sum =0;

        // for(int i=0,j=0;i<arr1.length;i++){
        //     sum = sum + arr1[i];            
        // }
        // System.out.println("sum : " + sum);




        //print sum of even number,
        int arr1 [] = {16,27,35,48,51};

        int sum = 0;  

        for(int i=0;i<arr1.length;i++){
            if(arr1[i] % 2 == 0)sum += arr1[i];
        }
        System.out.println("sum : " + sum);
    }    
}
