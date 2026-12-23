// Name: Achana Godfred, Student ID: 22270547, Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "5678");

        System.out.println("Deposit 10000: " + ama.deposit(10000));
        System.out.println("Deposit -50 (should fail): " + ama.deposit(-50));
        System.out.println("Wrong PIN (should fail): " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to self (should fail): " + ama.transfer(ama, 10, "1234"));
        System.out.println("More than balance (should fail): " + kofi.withdraw(1000, "5678"));
        System.out.println("Over daily limit (should fail): " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN (should fail): " + ama.withdraw(10, "1234"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}