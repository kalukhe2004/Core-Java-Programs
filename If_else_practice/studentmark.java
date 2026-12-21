package If_else_practice;

public class studentmark {
    public static void main(String args[]){

// example 1.Write a Java program to calculate a student's grade based on five subject marks.
        // Calculate total and percentage.
        // If any subject mark is below 35, the student fails.
        // 90% or above → Grade A+ 
        // 80% to below 90% → Grade A 
        // 70% to below 80% → Grade B 
        // 60% to below 70% → Grade C 
        // 35% to below 60% → Grade D 
        // Otherwise → Fail. 
        // Validate that every subject mark is between 0 and 100.
        int Html = 85;
        int Css = 70;
        int Java = 90;
        int Sql = 80;
        int Python = 90;

        if( Html < 0 || Html> 100 || 
            Css < 0 || Css > 100 ||
            Java < 0 || Java > 100 ||
            Sql < 0 || Sql > 100 ||
            Python < 0 || Python > 100
           ){
            System.out.println("Invalid marks");
        }
        else{
            int total = Html+Css+Java+Sql+Python;
            double percentage = total/5.0;

            System.out.println("Total marks = " + total);
            System.out.println("Percentage : " + percentage );

            if(Html < 35 || Css < 35 || Java < 35 || Sql < 35 ||Python < 35){
                System.out.println(" Student is Fail.. ");
            }
            else if(percentage >= 90){
                System.out.println("Garde A+ ");
            }
            else if(percentage >= 80){
                System.out.println("Garde A  ");
            }
            else if(percentage >= 70){
                System.out.println("Garde B  ");
            }
            else if(percentage >= 60){
                System.out.println("Garde C  ");
            }
            else{
                System.out.println("Garde D  ");
            }
        }

    }    
}
