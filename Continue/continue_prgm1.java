package Continue;

public class continue_prgm1 {
    public static void main(String args[]){
        // for(int i=1;i<=10;i++){
        //     if(i==5){
        //         continue;   // using continue value will be Skipped 
        //     }
        //     System.out.println(i);
        // }

        for(int i=1;i<=10;i++){
            if(i==5 || i==7){
                continue;   // using this value of 5 and 8 is skipped 
            }
            if(i==9){
                break;         // loop is break at that condition
            }
            System.out.println(i);
        }
    }    
}
