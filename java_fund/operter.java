
public class operter {
    
    public static void main(String args[]){
       
    //(1) Arithmatic opertors 
        // int a = 100 , b= 20;
        // System.out.println("Addition = "+ (a+b));
        // System.out.println("Substraction = " + (a-b));
        // System.out.println("Multiplication = " + (a*b));
        // System.out.println("Modulo/ remainder = " + (a%b));
        // System.out.println("Division = " + (a/b));

        //  Project use 1
        // double productprice = 799;
        // int quantity = 3;
        // double totalprice = productprice * quantity;  
        // System.out.println("Total Amount = " + totalprice);
        
        // double gst = totalprice * 0.18;
        // totalprice = totalprice + gst;
        // System.out.println("GSt : 18% = " + gst);
        // System.out.println("Total Amount = " + totalprice);

    //(2) Realtional operators
        // using relation opertors we can check only one condition and take decision..

        // int x = 100;
        // int y = 100;
        // System.out.println(x == y);
        // System.out.println(x != y);
        // System.out.println(x < y);
        // System.out.println(x > y);
        // System.out.println(x <= y);
        // System.out.println(x >= y);

        // project use 1
        // Authantication use : 
        // long datauserId = 101;
        // long enteruserId= 101;
        // boolean data = datauserId == enteruserId;
        // System.out.println(data);

        // project use 2
        // double salary = 45000;
        // boolean insurance = salary >= 30000;
        // System.out.println(insurance);

    //(3) Logical Opertors :

        //using logical opertors we can check multiple condition ...
        // 1) && and                              (3)
        // (2) || or 
         
        // && AND
        // int x = 100 , y = 50; 
        // System.out.println( x != y && x >y); // both condition are true 
 
        // project use1
           // int experience = 6;
           // double rating = 4.5 ;
           // boolean promotionEligible = (experience >= 5) && (rating >= 4);
           // System.out.println(promotionEligible);

        // project use2
            // double orderAmount = 1200;
            // boolean primeMember = true;
            // boolean freeDelivery = (orderAmount >= 999) && primeMember;
            // System.out.println(freeDelivery);

        // OR ||

        // boolean premiumplan = false;
        // boolean yearlyplan = true;

        // boolean watchContent = premiumplan || yearlyplan;
        // System.out.println(watchContent);

        //NOT (!)
        // boolean ismarried = false;
        // System.out.println(! ismarried);

        // boolean outstock = false;
        // boolean avilable = !outstock;
        // System.out.println(avilable);

    
    //(4) Assignment opertors
    // = , +=, -=,*=,/= ,%=

        // int a = 10;
        // int b = 10;
        // int c = 10;
        // int d = 10;
        // int e = 10;
        // int f = 10;

        // a = a+5;
        // b += 5;
        // c -= 5;
        // d *= 5;
        // e /= 5;
        // f %= 5;
        // System.out.println(a);
        // System.out.println(b);
        // System.out.println(c);
        // System.out.println(d);
        // System.out.println(f);

        // String  name = "Akanksha";
        // name += " kalukhe"; // bad way to use
        // System.out.println(name);

        // Real use  
        // double salary = 50000.0;
        // salary += 5000.0;
        // salary -= 2000.0;
        // System.out.println("Final salary : " + salary);
        
        // double balance = 20000;
        // balance /= 2;
        // System.out.println(balance);

        // double salary = 50000;
        // salary *= 0.80;
        // System.out.println(salary);

    //(5)unary Opertors
        //1) post Increment :Use the value first, then increase
        //2) pre Increment : Increase first, then use the value

        // Example 1
        // int tokenNumber = 1;
        // System.out.println("Patient Token: " + tokenNumber++); //x = 1 
        // System.out.println("Patient Token: " + tokenNumber++); // x = 2
        // System.out.println("Patient Token: " + tokenNumber++); // x = 3

        // Example 2
        // int a = 5;
        // int b = a++;
        // int c = ++a;
        // System.out.println(a); //7
        // System.out.println(b); //5
        // System.out.println(c); //7

        // Example 3
        // int score = 10;
        // score++; // 10 
        // int bonus = ++score; 
        // int finalScore = score++;  
        // System.out.println(score);//13
        // System.out.println(bonus); //12
        // System.out.println(finalScore); //12

        // Example 4
        // int x = 5;
        // int y = 10;

        // int a = x++ + ++x; 
        // int b = ++y + y++;
        // int c = x++ + y++;

        // System.out.println(x); // 8
        // System.out.println(y); //13
        // System.out.println(a); //12
        // System.out.println(b); //22
        // System.out.println(c); //19

    //(6)(Turnary Opertors) :
        // It is used to take the decision...       
        // (condition)? 1st experssion : 2nd expression.
        // if cond is true 1st expr will get execute.
        // if cond is false 2nd expe will get execute.

        // System.out.println((100 == 20)? "Hii" : "Hello");
        // System.out.println((100 == 100)? "Hii" : "Hello");
   
        // int x = 10, y = 20;
        // int result =(x == y)?100: 200;
        // String  result2 =(x == y)?"Hii": "Akanksha"; // datatype required 
        // Object  result3 =(x == y)?"Hii": 100;

        // System.out.println(result);
        // System.out.println(result2);
        // System.out.println(result3);

        // double salary = 50000.00;
        // double bonus = 2000.00;
        // float performancerating = 3.5f;

        // Object obj = (performancerating >= 4)?salary + bonus : "Bonus not apply";
        // System.out.println(obj);

    //(7) Bitwise opertor     
    // not use in project raraly use 

}    
}
    

