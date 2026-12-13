import jdk.swing.interop.SwingInterOpUtils;

public class BankAccountCalculator {
    public static  void main(){
        System.out.println("===== BANK ACCOUNT======");
        int balance=5000;
        System.out.println("initial Balance:"+balance);
        balance+=2000;
        System.out.println("After Deposit:"+balance);
        balance-=1500;
        System.out.println("After Withdrawal:"+balance);
        balance+=500;
        System.out.println("Final Balance:"+balance);
        System.out.println("==============================");
        int number = 10;

        int a = number++;
        int b = ++number;

        System.out.println("Number: " + number);
        System.out.println("A: " + a);
        System.out.println("B: " + b);
    }
}
