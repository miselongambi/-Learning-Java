public class LaptopShopSalesCalculator {
    public static void main(String args[]){
        int laptopPrice = 5500;
        int quantity = 1;
        //declaration and initialization of quantity
        int totalSales =0;

        while(quantity<=5){
            totalSales+=laptopPrice;
            quantity++;

//this is the while loop where repetiton takes place
        }

        System.out.println("===== LAPTOP SHOP SALES REPORT =====");
        System.out.println("Laptop Price: K"+laptopPrice);
        System.out.println("Laptops Sold: 5 ");
        System.out.println("Total Sales: k"+totalSales);
        System.out.println("====================================");



    }
}
