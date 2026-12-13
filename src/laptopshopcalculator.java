public class laptopshopcalculator {
    public static void main(String []args){
        double laptop_price;
        int laptops_purchased;
        laptop_price=5500;
        //declaration of the laptop price and laptps purchased
        laptops_purchased=4;
        double money_paid=25000;
         double total_cost=laptop_price * laptops_purchased;
         //calculating the total cost of the laptops purchased
         double remaining_money=money_paid-total_cost;
         double  cost_per_person=total_cost/laptops_purchased;
         double ramainder=money_paid%4;

        System.out.println("===== LAPTOP SHOP CALCULATOR =====");
        System.out.println("Laptop Price: K"+laptop_price);
        System.out.println("Quantity: "+laptops_purchased);
        System.out.println("Total Cost: K" +total_cost);
        System.out.println("Remaining Money: K"+ remaining_money);
        System.out.println("Cost Per Person: K"+cost_per_person);
        System.out.println("Remainder: K"+ramainder);
        System.out.println("=================================");





    }
}
