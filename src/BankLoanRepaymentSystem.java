public class BankLoanRepaymentSystem {
    public static void main(String []args ) {
        double monthlySalary = 8000;
        double requestedLoan = 120000;
        int minimumSalary = 5000;
        int maximumLoan = 30000;
        //we are delcaring the maximum loan varable and instiating it with a vlaue
        double availableFunds = 100000;
        int approvedLoans = 5;
        int period =12;
        double monthlyRepayment = requestedLoan / period;
        // we are calculating the amount the person will be paying on a monthy basis
        boolean loanApproved;
        if (monthlySalary >= minimumSalary && requestedLoan <= maximumLoan && availableFunds >=100000) {
            loanApproved = true;
            availableFunds-=requestedLoan;
            approvedLoans++;
            }else{
            loanApproved=false;
        }
        System.out.println("========= BANK LOAN REPAYMENT SYSTEM =========");
        System.out.println();
        System.out.println("Customer Monthly Salary:K "+monthlySalary);
        System.out.println("Requested Loan:K "+requestedLoan);
        System.out.println("Loan Repayment Period: "+period + " Months");
        System.out.println("Monthly Repayment: K"+monthlyRepayment);
        System.out.println("Loan Approved: "+loanApproved);
        System.out.println("Remaining Bank Funds:K "+availableFunds);

        System.out.println("Total Approved Loans: "+approvedLoans);
        System.out.println();
        System.out.println("==============================================");

    }


}
