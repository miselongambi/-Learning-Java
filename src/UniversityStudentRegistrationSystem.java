public class UniversityStudentRegistrationSystem {
    public static void main(String[] args) {
        String studentName = "Miselo";
        int age = 22;
        double feesPaid = 5000;
        double requiredFees = 5000;
        boolean qualificationsMet = true;
        int departmentChoice = 1;
        boolean registrationSuccessful = false;


        if (age >= 18) {
            System.out.println("Age requirement satisfied.");
            if (qualificationsMet) {
                System.out.println("Academic qualifications accepted.");
                if (feesPaid >= requiredFees) {
                    System.out.println("Fees payment confirmed.");
                    registrationSuccessful = true;
                } else {
                    System.out.println("Please complete your tuition fee payment.");
                }
            } else {
                System.out.println("Academic qualifications not met.");
            }
        }else{
            System.out.println("You do not meet the age requirement.");
        }

        if(registrationSuccessful){
            System.out.println("REGISTRATION SUCCESSFUL!");
        }else{
            System.out.println("REGISTRATION FAILED!");
        }



    }
}