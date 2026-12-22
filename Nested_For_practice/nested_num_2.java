package Nested_For_practice;

// @ @ @ @ @ 
// 2 2 2 2 2 
// 0 0 0 0 0 
// 4 4 4 4 4 
// X X X X X

public class nested_num_2{
    public static void main(String args[]){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                
                if(i==1){
                    System.out.print("@ ");
                }else if(i==3){
                    System.out.print("0 ");
                }else if(i==5){
                    System.out.print("X ");
                }else{
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }
    }
    
}
