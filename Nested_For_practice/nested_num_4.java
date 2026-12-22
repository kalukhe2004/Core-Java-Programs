package Nested_For_practice;

// 1 3 5 7 9
// 1 3 5 7 9
// 1 3 5 7 9
// 1 3 5 7 9
// 1 3 5 7 9
 
public class nested_num_4 {
    public static void main(String args[]){
        // for(int i =1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         System.out.print(2*j-1 + " ");

        //                         //2*1 = 2-1 = 1
        //                         //2*2 = 4-1 = 3
        //                         //2*3 = 6-1 = 5
        //                         //2*4 = 8-1 = 7
        //                         //2*5 = 10-1 =9
        //     }
        //     System.out.println();
        // }
        
// 1 1 1 1 1 
// 3 3 3 3 3 
// 5 5 5 5 5 
// 7 7 7 7 7 
// 9 9 9 9 9
        
        for(int i =1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(2*i-1 + " ");
            }
            System.out.println();
        }        
    }
    
}
