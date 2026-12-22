package Array;

public class array_program2 {
    public static void main(String args[]){
        //int marks [] = new int[0];   
        // Its allow no error here.
        // but it will not get memory
        
        //int marks [] = new int[-1]; 
        //Exception in thread "main" java.lang.NegativeArraySizeException: -1

        int marks [] = new int[5];
        
        // Integer defult value is zero = '0'
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);
    
        //System.out.println(marks[5]);
        //Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5

        //System.out.println(marks[-1]);
        //Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 5

    }        
}
