public class Main {

    public static void main(String[] args) {

        // Création des objets
        CheckingAccount checking =
                new CheckingAccount("CHK001", 500000, 100000);

        SavingsAccount savings =
                new SavingsAccount("SVG001", 300000);

        COD cod =
                new COD("COD001", 1000000);

        // Affichage des informations
        System.out.println("=== Checking Account ===");
        checking.displayChecking();

        System.out.println();

        System.out.println("=== Savings Account ===");
        savings.display();

        System.out.println();

        System.out.println("=== COD Account ===");
        cod.display();
    }
}