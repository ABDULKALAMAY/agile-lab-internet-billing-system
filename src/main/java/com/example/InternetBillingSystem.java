import java.util.Locale;
import java.util.Scanner;

/**
 * Console application for calculating monthly internet data bills.
 */
public class InternetBillingSystem {
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Internet Data Usage Billing System ===");
        System.out.println("Available plans: Basic, Standard, Premium");

        int customerCount = readInt("Enter number of customers: ", 1);
        double totalRevenue = 0.0;

        for (int customerNumber = 1; customerNumber <= customerCount; customerNumber++) {
            System.out.printf("\n--- Customer %d of %d ---%n", customerNumber, customerCount);
            Customer customer = readCustomer();
            Bill bill = Bill.calculate(customer);
            printBill(customer, bill);
            totalRevenue += bill.total;
        }

        if (customerCount > 1) {
            System.out.printf("\nTotal expected revenue: $%.2f%n", totalRevenue);
        }

        INPUT.close();
    }

    private static Customer readCustomer() {
        String name = readText("Customer name: ");
        String customerId = readText("Customer ID: ");
        Plan plan = readPlan();
        double dataUsed = readDouble("Data used this month (GB): ", 0.0);
        return new Customer(name, customerId, plan, dataUsed);
    }

    private static Plan readPlan() {
        while (true) {
            String value = readText("Plan type (Basic/Standard/Premium): ");
            try {
                return Plan.valueOf(value.toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException exception) {
                System.out.println("Invalid plan. Choose Basic, Standard, or Premium.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readInt(String prompt, int minimum) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(INPUT.nextLine().trim());
                if (value >= minimum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Ask again with the same prompt.
            }
            System.out.printf("Enter a whole number of at least %d.%n", minimum);
        }
    }

    private static double readDouble(String prompt, double minimum) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(INPUT.nextLine().trim());
                if (Double.isFinite(value) && value >= minimum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Ask again with the same prompt.
            }
            System.out.printf("Enter a number of at least %.1f.%n", minimum);
        }
    }

    private static void printBill(Customer customer, Bill bill) {
        System.out.println("\n========== MONTHLY BILL ==========");
        System.out.println("Customer : " + customer.name);
        System.out.println("ID       : " + customer.customerId);
        System.out.println("Plan     : " + customer.plan.displayName);
        System.out.printf("Usage    : %.2f GB%n", customer.dataUsedGb);
        System.out.printf("Included : %.2f GB%n", customer.plan.includedGb);
        System.out.printf("Base fee : $%.2f%n", bill.baseCharge);
        System.out.printf("Extra GB : %.2f GB%n", bill.extraGb);
        System.out.printf("Extra fee: $%.2f%n", bill.extraCharge);
        System.out.printf("TOTAL    : $%.2f%n", bill.total);
        System.out.println("==================================");
    }

    private record Customer(String name, String customerId, Plan plan, double dataUsedGb) {
    }

    private enum Plan {
        BASIC("Basic", 50.0, 19.99, 1.50),
        STANDARD("Standard", 150.0, 39.99, 1.00),
        PREMIUM("Premium", 300.0, 69.99, 0.50);

        private final String displayName;
        private final double includedGb;
        private final double monthlyFee;
        private final double extraGbRate;

        Plan(String displayName, double includedGb, double monthlyFee, double extraGbRate) {
            this.displayName = displayName;
            this.includedGb = includedGb;
            this.monthlyFee = monthlyFee;
            this.extraGbRate = extraGbRate;
        }
    }

    private record Bill(double baseCharge, double extraGb, double extraCharge, double total) {
        private static Bill calculate(Customer customer) {
            double extraGb = Math.max(0.0, customer.dataUsedGb - customer.plan.includedGb);
            double extraCharge = extraGb * customer.plan.extraGbRate;
            return new Bill(customer.plan.monthlyFee, extraGb, extraCharge,
                    customer.plan.monthlyFee + extraCharge);
        }
    }
}
