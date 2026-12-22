package Continue;

public class continue_string_arr {
    public static void main(String args[]){

        String [] email = new String[5];

        email[0] = "akanksha@gmail.com";
        email[1] = "aray.com";
        email[2] = "riya@gmail.com";
        email[3] = "sapna@";
        email[4] = "ram@gmail";

        for(int i=0;i<5;i++){
            if(!email[i].contains("@") || !email[i].endsWith(".com")){
                continue; // skip the Invalid emails
            }
            System.out.println(email[i]);
        }

        // String location [] = new String[4];
        
        // location[0] = "pune";
        // location[1] = "mumbai";
        // location[2] = "phaltan";
        // location[3] = "pune";
        // location[4] = "Baramati";
        
        // for(int i=0;i<5;i++){
        //     if(location[i].contains("pune")){
        //         continue;
        //     }
        //     System.out.println(location[i]);
        // }
    }    
}
