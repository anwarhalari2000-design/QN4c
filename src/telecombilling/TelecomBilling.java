package telecombilling;

public class TelecomBilling {
    public static void main(String[] args) {
        double initialLoad = 10000;
        double serviceCharge = initialLoad * 0.10;
        double balance = initialLoad - serviceCharge;

        int callDurationSeconds = 5 * 60; // 5 minutes
        double callCostPerSecond = 200;
        double totalCallCost = callDurationSeconds * callCostPerSecond;

        double finalBalance = balance - totalCallCost;

        System.out.println("Initial load: UGX " + initialLoad);
        System.out.println("Service charge (10%): UGX " + serviceCharge);
        System.out.println("Balance before call: UGX " + balance);
        System.out.println("Call cost: UGX " + totalCallCost);
        System.out.println("Final balance: UGX " + finalBalance);
    }
}
