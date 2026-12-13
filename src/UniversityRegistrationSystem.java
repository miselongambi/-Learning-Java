public class UniversityRegistrationSystem {
    public static void main(String []args){
        int age=22;
        double fees_paid=1500;
        double required_fees=1500;
        boolean prerequisities_passed=true;
        boolean check_age=age>=18;
        boolean check_required_fees=fees_paid>=required_fees;
        boolean passed_preq=prerequisities_passed==true;
        boolean canRegister=check_age && check_required_fees && passed_preq;
        System.out.println("===== UNIVERSITY REGISTRATION =====");
        System.out.println("Student Age: " +  age);
        System.out.println("Fees Paid: "  + fees_paid);
        System.out.println("Required Fees: "  + required_fees);
        System.out.println("Prerequisites Passed: " + passed_preq);
        System.out.println("Eligible to Register: " +canRegister);
        System.out.println("===================================");


    }
}
