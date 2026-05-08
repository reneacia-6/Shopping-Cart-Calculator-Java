import java.util.Scanner;

// remember you need to change the class name to match the file name
// remember java class names should be PascalCase
// your class name should be ShoppingCartCalculator
public class Shoppingcartcalculator {
    public static final double ITEM_PRICE = 20.0;
    public static final double DISCOUNT_RATE = 0.10;
 
    // here you need to declare your variables using "private"
    // changed variable names
    private int quantity;
    private double totalCostBeforeDiscount;
    private double discount;
    private double totalCostAfterDiscount;
        
    //removed static from method headers
    public double calculateTotalCost(int quantity) {
        // return ITEM_PRICE * quantity: 
        // [here you had a colon instead of a semicolon]
        return ITEM_PRICE * quantity;
    }
    
    //changed int to double
    //changed variable
    public double calculateDiscountedCost(double totalCost)
    {
        return totalCost * DISCOUNT_RATE;
    }

    public double calculateFinalCost(int quantity) 
    {
        // double = calculateTotalCost(total);
        // double discount = calculateDiscountedCost(total);
        // return total - discount;
        double totalCost = calculateTotalCost(quantity);
        double discountApplied = calculateDiscountedCost(totalCost);
        return totalCost - discountApplied;
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // you did not call your class to perform calculations
        // you need to initialize your class here
        Shoppingcartcalculator cart = new Shoppingcartcalculator();

        System.out.print("Enter the quantity of items: ");
        cart.quantity = input.nextInt();

        cart.totalCostBeforeDiscount = cart.calculateTotalCost(cart.quantity);
        cart.discount = cart.calculateDiscountedCost(cart.totalCostBeforeDiscount);
        cart.totalCostAfterDiscount = cart.calculateFinalCost(cart.quantity);

        System.out.println("===== Shopping Cart Summary =====");
        System.out.println("Quantity of items: " + cart.quantity);
        System.out.println("Total before discount: R" + cart.totalCostBeforeDiscount);
        System.out.println("Discount applied: R" + cart.discount);
        System.out.println("Final total after discount: R" + cart.totalCostAfterDiscount);

        input.close();
    }
}