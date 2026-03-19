public class SalaryTaxArray {
    public static void main(String args[]) {

        double salary[] = { 95000, 120000, 110000, 98000,150000, 105000, 99000, 130000,100000, 170000, 115000, 90000 };

        double totalNetSalary = 0;
        double totalTax = 0;

        for (int i = 0; i < 12; i++) {

            double tax = 0;

            if (salary[i] > 100000) {
                tax = salary[i] * 0.18;
            }

            double netSalary = salary[i] - tax;

            totalNetSalary = totalNetSalary +netSalary;
            totalTax = totalTax + tax;

            System.out.println("Month: " + (i + 1));
            System.out.println("Salary: " + salary[i]);
            System.out.println("Tax: " + tax);
            System.out.println("Net Salary: " + netSalary);
            System.out.println("------------------------");
        }

        System.out.println("Total Tax: " + totalTax);
        System.out.println("Total Net Salary: " + totalNetSalary);

    }
} 