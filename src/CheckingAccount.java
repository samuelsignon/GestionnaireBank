// Classe enfant qui hérite de BankAccount
public class CheckingAccount extends BankAccount {

    // Nouvel attribut
    private double limit;

    // Constructeur
    public CheckingAccount(String account, double balance, double limit) {
        super(account, balance);
        this.limit = limit;
    }

    // Affichage
    public void displayChecking() {
        display();
        System.out.println("Limite : " + limit);
    }
}