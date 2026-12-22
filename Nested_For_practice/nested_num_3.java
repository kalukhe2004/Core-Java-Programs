package Nested_For_practice;

// 1 2 1 2 1 
// 1 2 1 2 1 
// 1 2 1 2 1 
// 1 2 1 2 1 
// 1 2 1 2 1

public class nested_num_3 {
    public static void main(String args[]){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){

                if(j%2 != 0){
                    System.out.print("1 ");
                }else{
                    System.out.print("2 ");
                }
            }
            System.out.println();            
        }        
    }    
}
