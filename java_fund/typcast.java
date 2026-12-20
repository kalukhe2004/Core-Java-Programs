public class typcast { 
   // Implicit Typecasting
   // byte == short == int == long
   // if smaller datatype value converted into larger datatype value is called implicit casting .

   public static void main(String args[] ){
        int i = 20;
        long l = i;
      // impilcit type casting is done using complier automatic.
         System.out.println(l);

      // Explicit Typecasting :-
        // if larger datatype value converted into samller datatype.
        // data can be loss
    
        long l2 = 457783224;
        int i2 = (int)l2;
        System.out.println(i2);
      // double == float == long == int == short == byte
      //boolen = true/false

        byte b1 = 10;
        byte b2 = 20;
      //byte add = b2 + b1;   //error
      //short add = b2 + b1;  // error
        int add = b2 + b1;       // take larage data type to store its addition
        System.out.println(add);

        int a = 20;
        long b = 30;

        long add2 = b+a; // take long
        System.out.println(add2);

      // result always store in bigger datatype of variable

        float f = 20.5f;
        double d = 30.00;

        double add3 = f+d;
        System.out.println(add3);

    
     }

     
    
}
