// Name: Afful Desmond Baidoo | Student ID: 22450731 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet(
                "Kofi Asare", "0209876543", "4321");

        System.out.println("Valid deposit: " + ama.deposit(7000.0));
        System.out.println("Invalid deposit: " + ama.deposit(-100.0));

        System.out.println("Withdrawal with wrong PIN: "
                + ama.withdraw(500.0, "0000"));
        System.out.println("Successful withdrawal: "
                + ama.withdraw(1000.0, "1234"));

        System.out.println("Successful transfer: "
                + ama.transfer(kofi, 500.0, "1234"));

        System.out.println("Withdrawal larger than balance: "
                + ama.withdraw(6000.0, "1234"));
        System.out.println("Withdrawal over daily limit: "
                + ama.withdraw(4000.0, "1234"));

        System.out.println("PIN changed: "
                + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Wallets at the end:");
        System.out.println(ama);
        System.out.println(kofi);
    }
}