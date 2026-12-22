package control_stetment;
import java.util.*;

// FOOD Order and Delivery Application..
public class if_food_project {    
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("   Welcome to food delivery application  ");

        System.out.println("1.pizza - 400rs");
        System.out.println("2.Burger - 300rs");
        System.out.println("3.Noodles - 500rs");
        
        System.out.print("What you want Order Today ?  ");
       
        String ordername = "";
        int qty = 0;
        double orderprice = 0;
        double discount = 0;
        double gst =0;
        double totalprice = 0;
        double servicecharges =0;
        double Finalprice = 0;
        double deliverycharges =0;
        boolean isPaymentsuccessful = false;

        int choice = sc.nextInt();        
        if(choice ==1){
            ordername = "Pizza";
            orderprice = 400;
            
            System.out.print("How many quantity you want order = " );
            qty = sc.nextInt();
            totalprice = orderprice*qty;

            if(totalprice >1000){
                // Apply 5% Discount..

                discount = totalprice * 0.05;
                totalprice -= discount;
                //totalprice = totalprice - discount;

                System.out.println("You got free delivery.");
                gst = 40;
                servicecharges = 30;
                Finalprice = totalprice + gst + servicecharges;

                System.out.println("How you want pay your Bill.. ");
                System.out.println("1.phonepay");
                System.out.println("2.Credit card");
                System.out.println("3.Cash");
                
                int num = sc.nextInt();

                if(num == 1){
                    System.out.println("Enter your number.. ");
                    String phonepaynumber = sc.next();
                    if(phonepaynumber.length() == 10){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;

                    }else{
                        System.out.println("Invalid phonepaynumber..");
                    }
                }else if(num == 2){
                    System.out.println("Enter creditcard number..");
                    String cardnumber = sc.next();
                    if(cardnumber.length() == 8){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;
                    }else{
                        System.out.println("Invalid detiled ...please check");
                    }
                }else if (num == 3){
                    System.out.println("Cash on Delivery..");
                }


            }else{
                System.out.println("No discount..");
                System.out.print("Delivery chargaes is apply");
                deliverycharges = 50;
                gst = 30;
                servicecharges = 20;
                Finalprice = totalprice + gst + servicecharges; 
                
                System.out.println("How you want pay your Bill..");
                System.out.println("1.phonepay");
                System.out.println("2.Credit card");
                System.out.println("3.Cash");
                
                int num = sc.nextInt();

                if(num == 1){
                    System.out.println("Enter your number..");
                    String phonepaynumber = sc.next();
                    if(phonepaynumber.length() == 10){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;

                    }else{
                        System.out.println("Invalid phonepaynumber..");
                    }
                }else if(num == 2){
                    System.out.println("Enter creditcard number..");
                    String cardnumber = sc.next();
                    if(cardnumber.length() == 8){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;
                    }
                }else if(num == 3){
                    System.out.println("Cash on Delivery..");
                    isPaymentsuccessful = true;
                }   
            }
        }else if(choice == 2){
            ordername = "Burgar";
            orderprice = 300;

            System.out.print("How many quanty you can want order...  ");
            qty = sc.nextInt();
            totalprice = orderprice*qty;

            if(totalprice >1000){
                // Apply 5% Discount..

                discount = totalprice * 0.05;
                totalprice -= discount;
                //totalprice = totalprice - discount;

                System.out.println("You got free delivery.");
                gst = 40;
                servicecharges = 30;
                Finalprice = totalprice + gst + servicecharges;

                System.out.println("How you want pay your Bill..");
                System.out.println("1.phonepay");
                System.out.println("2.Credit card");
                System.out.println("3.Cash");
                
                int num = sc.nextInt();

                if(num == 1){
                    System.out.println("Enter your number..");
                    String phonepaynumber = sc.next();
                    if(phonepaynumber.length() == 10){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;

                    }else{
                        System.out.println("Invalid phonepaynumber..");
                    }
                }else if(num == 2){
                    System.out.println("Enter creditcard number..");
                    String cardnumber = sc.next();
                    if(cardnumber.length() == 8){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;
                    }else{
                        System.out.println("Invalid detiled ...please check");
                    }
                }else if (num == 3){
                    System.out.println("Cash on Delivery..");
                }


            }else{
                System.out.println("No discount..");
                System.out.print("Delivery chargaes is apply");
                deliverycharges = 50;
                gst = 30;
                servicecharges = 30;
                Finalprice = totalprice + gst + servicecharges; 
                
                System.out.println("How you want pay your Bill..");
                System.out.println("1.phonepay");
                System.out.println("2.Credit card");
                System.out.println("3.Cash");
                
                int num = sc.nextInt();

                if(num == 1){
                    System.out.println("Enter your number..");
                    String phonepaynumber = sc.next();
                    if(phonepaynumber.length() == 10){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;

                    }else{
                        System.out.println("Invalid phonepaynumber..");
                    }
                }else if(num == 2){
                    System.out.println("Enter creditcard number..");
                    String cardnumber = sc.next();
                    if(cardnumber.length() == 8){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;
                    }
                }else if(num == 3){
                    System.out.println("Cash on Delivery..");
                    isPaymentsuccessful = true;
                }   
            }            
        }else if (choice == 3){
            ordername = "Noodles";
            orderprice = 500;
            System.out.print("How many quantity you want order = " );
            qty = sc.nextInt();
            totalprice = orderprice*qty;

            if(totalprice >1000){
                // Apply 5% Discount..

                discount = totalprice * 0.05;
                totalprice -= discount;
                //totalprice = totalprice - discount;

                System.out.println("You got free delivery.");
                gst = 40;
                servicecharges = 30;
                Finalprice = totalprice + gst + servicecharges;

                System.out.println(" How you want pay your Bill.. ");
                System.out.println("1.phonepay");
                System.out.println("2.Credit card");
                System.out.println("3.Cash");
                
                int num = sc.nextInt();

                if(num == 1){
                    System.out.println(" Enter your number.. ");
                    String phonepaynumber = sc.next();
                    if(phonepaynumber.length() == 10){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;

                    }else{
                        System.out.println("Invalid phonepaynumber..");
                    }
                }else if(num == 2){
                    System.out.println("Enter creditcard number..");
                    String cardnumber = sc.next();
                    if(cardnumber.length() == 8){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;
                    }else{
                        System.out.println("Invalid detiled ...please check");
                    }
                }else if (num == 3){
                    System.out.println("Cash on Delivery..");
                }


            }else{
                System.out.println("No discount..");
                System.out.print("Delivery chargaes is apply");
                deliverycharges = 50;
                gst = 30;
                servicecharges = 20;
                Finalprice = totalprice + gst + servicecharges; 
                
                System.out.println("How you want pay your Bill..");
                System.out.println("1.phonepay");
                System.out.println("2.Credit card");
                System.out.println("3.Cash");
                
                int num = sc.nextInt();

                if(num == 1){
                    System.out.println("Enter your number..");
                    String phonepaynumber = sc.next();
                    if(phonepaynumber.length() == 10){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;

                    }else{
                        System.out.println("Invalid phonepaynumber..");
                    }
                }else if(num == 2){
                    System.out.println("Enter creditcard number..");
                    String cardnumber = sc.next();
                    if(cardnumber.length() == 8){
                        System.out.println("Payment is in processing..");
                        System.out.println("Payment is Successful");
                        isPaymentsuccessful = true;
                    }
                }else if(num == 3){
                    System.out.println("Cash on Delivery..");
                    isPaymentsuccessful = true;
                }   
            }
        }
            if(isPaymentsuccessful == true){  

                System.out.println(" ****  your Final reciept  ****");
                System.out.println("Order              : " + ordername);
                System.out.println("Qty                : " + qty);
                System.out.println("Discount           : " + discount);
                System.out.println("Total price        : " + totalprice);                
                System.out.println("Gst                : " + gst);
                System.out.println("Service charges    : " + servicecharges);
                System.out.println("deliverycharges    : " + deliverycharges);
                System.out.println("Final price to pay : " + Finalprice);

                System.out.println("Your Order is on the Way ...");
            }
            
            
          

    }
    
}
