package Nested_For_practice;
// 4 4 4 4 
// 3 3 3 3 
// 2 2 2 2 
// 1 1 1 1 
public class nested_4 {
    public static void main(String args[]){
        
        // for(int i=4;i>=1;i--){
        //     for(int j=1;j<=4;j++){
        //         System.out.print(i + " ");
        //      }
        //     System.out.println();
        // }

       // 4 3 2 1 
       // 4 3 2 1 
       // 4 3 2 1 
       // 4 3 2 1

        for(int i=1;i<=4;i++){
            for(int j=4;j>=1;j--){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }    
}
