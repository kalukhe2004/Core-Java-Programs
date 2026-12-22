package Nested_For_practice;

// A B C D 
// E F G H 
// I J K L 
// M N O P

public class ASCI {
        public static void main(String args[]){
        char ch = 65;
        for(int i =1;i<=4;i++){
            for(int j=1;j<=4;j++){
                System.out.print(ch + " ");
                ch++;
            }
            System.out.println();
        }        
    }    
}
