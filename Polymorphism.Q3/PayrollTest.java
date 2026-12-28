public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[] {
            new Employee("Kwame Mensah", "EMP001", 5000.00),
            new HourlyEmployee("Ama Serwaa", "EMP002", 25.00, 180.0),
            new CommissionEmployee("Kofi Boateng", "EMP003", 2000.00, 50000.00, 0.08),
            new Intern("Esi Nyarko", "EMP004")
        };

        System.out.println("=== STAFF PAYROLL ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        // Test both bonus versions on the first employee
        Employee sample = staff[0];
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n",
            sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
            sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("\n=== DESCRIPTIONS ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}