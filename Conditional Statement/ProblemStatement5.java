class Tester {
    public static void main(String[] args) {
        int accountNumber = 1001;
        long accountBalance = 250000;
        int salary = 40000;
        String loanType = "Car";
        long loanAmountExpected = 300000;
        int emisExpected = 30;

        long eligibleLoanAmount = 0;
        int eligibleEmis = 0;

        // 1. Account aur Balance validation
        if ((accountNumber >= 1000 && accountNumber <= 1999) && (accountBalance >= 1000)) {
            
            // 2. Salary aur Loan Type ke hisab se eligibility set karein
            if (salary > 25000 && loanType.equals("Car")) {
                eligibleLoanAmount = 500000;
                eligibleEmis = 36;
            } else if (salary > 50000 && loanType.equals("House")) {
                eligibleLoanAmount = 6000000;
                eligibleEmis = 60;
            } else if (salary > 75000 && loanType.equals("Business")) {
                eligibleLoanAmount = 7500000;
                eligibleEmis = 84;
            } else {
                System.out.println("Not eligible for the requested loan type or insufficient salary.");
                return;
            }

            // 3. Expected amount aur EMI check karein (<= aur && ke saath)
            if (loanAmountExpected <= eligibleLoanAmount && emisExpected <= eligibleEmis) {
                System.out.println("eligibleLoanAmount=" + eligibleLoanAmount);
                System.out.println("eligibleEmis=" + eligibleEmis);
            } else {
                System.out.println("The bank does not provide the loan.");
            }

        } else {
            System.out.println("Invalid account number or insufficient account balance.");
        }
    }
}