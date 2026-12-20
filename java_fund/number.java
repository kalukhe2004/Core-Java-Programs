public class number {
    public static void main(String args[]){

        int a = 100,b = 300;
        int temp = 0;
        
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        temp = a;
        a = b;
        b = temp;
        System.out.println("After swaping the number ");
        System.out.println("a = "+ a);
        System.out.println("b = " + b);
        

    }
    
}
