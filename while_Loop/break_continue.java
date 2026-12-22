package while_Loop;

public class break_continue {
    public static void main(String args[]){
        
        //Break

        //It is used to break/stop the loop execuation
        //break can used within any loop or switch case statement only

        // for(int i=1;i<=10;i++){
        //     System.out.println(i);
        //     break;         // wrong use of break it warning to i 
        // }

        // way 1. use of break

        //  for(int i=1;i<=10;i++){
        //     System.out.println(i);
        //     if(i==5){
        //         break;          // we can write like this
        //     }
        //}

        // way 2. use of break
        // for(int i=1,k=1;i<=5;i++){
        //     System.out.println("Outer loop : " + i);
        //     for(int j=1;j<=5;j++){
        //         System.out.println("Inner loop : " + k);
        //         k++;
        //     }
        //     System.out.println("===================================");
        //     break;
        // }

        // way 3. use of break
        // for(int i=1,k=1;i<=5;i++){
        //     System.out.println("Outer loop : " + i);
        //     for(int j=1;j<=5;j++){
        //         System.out.println("Inner loop : " + k);
        //         k++;
        //     }
        //     System.out.println("===================================");
        //     if(i==3){
        //         break;
        //     }
        //}

        // way 4. use of break
        // for(int i=1,k=1;i<=5;i++){
        //     System.out.println("Outer loop : " + i);
        //     for(int j=1;j<=5;j++){
        //         System.out.println("Inner loop : " + k);
        //         k++;
        //         break;
        //     }
        //     System.out.println("===================================");            
        // }

        
        // // way 5. use of break
        // for(int i=1,k=1;i<=5;i++){
        //     System.out.println("Outer loop : " + i);
        //     for(int j=1;j<=5;j++){
        //         System.out.println("Inner loop : " + k);
        //         k++;
        //         if(j==3)
        //         break;
        //     }
        //     System.out.println("===================================");            
        // }


        // way 6. use of break
        // for(int i=1,k=1;i<=5;i++){
        //     System.out.println("Outer loop : " + i);
        //     for(int j=1;j<=5;j++){
        //         System.out.println("Inner loop : " + k);
        //         k++;
        //         if(i==3)
        //         break;
        //     }
        //     System.out.println("===================================");            
        // }

        for(int i=1,k=1;i<=5;i++){
            System.out.println("Outer loop : " + i);
            for(int j=1;j<=5;j++){
                System.out.println("Inner loop : " + k);
                k++;
                if(i==5) // it break only outer loop it affect on outer loop  
                break;
            }
            System.out.println("===================================");            
        }

    }
    
}
