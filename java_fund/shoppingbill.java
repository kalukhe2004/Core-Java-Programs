public class shoppingbill {
    public static void main(String[] args) {

        int laptop = 50000;
        int mouse = 500;
        int keyboard = 1000;

        int total = laptop + mouse + keyboard;

        double discount = total * 10 / 100;

        double finalAmount = total - discount;

        System.out.println("Total Amount: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
    
}
