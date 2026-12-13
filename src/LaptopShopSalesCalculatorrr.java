public class LaptopShopSalesCalculatorrr {
    public static  void main(String args []){

        double laptopPrice =5500;
        int stock =10;
        int quantityPurchased =2;
        double customerMoney=12000;

        int totalsales=0;

        double total_cost = laptopPrice*quantityPurchased;
        double remaining_Money=customerMoney-total_cost;

        boolean canPurchase=customerMoney>=total_cost && quantityPurchased<=stock;

          if(canPurchase) {
              stock -= quantityPurchased;
              totalsales++;
          }


        System.out.println("======= LAPTOP SHOP SALES SYSTEM =======");
        System.out.println("Laptop Price: "+laptopPrice);
        System.out.println("Initial Stock: "+stock);
        System.out.println("Quantity Purchased: "+quantityPurchased);
        System.out.println("Total Cost: "+total_cost);
        System.out.println("Customer Money: "+ customerMoney);
        System.out.println("Remaining Money: "+remaining_Money );
        System.out.println("Remaining Stock: "+stock);
        System.out.println("Purchase Approved: "+canPurchase);
        System.out.println("Total Sales: "+totalsales);
        System.out.println("========================================");








    }
}
