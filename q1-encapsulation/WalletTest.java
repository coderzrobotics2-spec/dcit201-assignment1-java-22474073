// Name: Sachey Valikem Selorm, Student ID: 22474073, Question 1

public class WalletTest {
    public static void main(String[] args) {

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0551234567", "4321");

        System.out.println("Valid deposit 9000: " + ama.deposit(9000));
        System.out.println("Invalid deposit -50: " + ama.deposit(-50));

        System.out.println("Withdraw 100, wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 1000, right PIN: " + ama.withdraw(1000, "1234"));

        System.out.println("Transfer 2000 from Ama to Kofi: " + ama.transfer(kofi, 2000, "1234"));

        System.out.println("Kofi withdraws 5000 (more than balance): " + kofi.withdraw(5000, "4321"));

        System.out.println("Ama withdraws 2500 (breaks daily limit): " + ama.withdraw(2500, "1234"));

        System.out.println("Change PIN: " + ama.changePin("1234", "5678"));

        System.out.println("Withdraw with old PIN: " + ama.withdraw(100, "1234"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(100, "5678"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
            System.out.println("ERROR: this should not print");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());

        System.out.println(ama);
        System.out.println(kofi);
    }
}
