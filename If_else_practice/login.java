package If_else_practice;

public class login {
    public static void main(String args[]){
        
        String username = "admin";
        String password = "Java@123";

        // Important interview concept: 
        // Why use .equals() instead of ==?
        // Because .equals() compares the content of Java strings, 
        // while == compares object references.

        if(username.equals("admin") && password.equals("Java@123")){
            System.out.println("Login successful ...");
        }
        else if(!username.equals("admin") && !password.equals("password")){
            System.out.println("Invalid credentials...! ");
        }
        else if(!username.equals("admin")){
            System.out.println("Invalid Username ...");
        }
        else{
            System.out.println("Invalid Password ...");
        }       
    }    
}

        
    
    