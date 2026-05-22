// Classe parent
public class BankAccount {

    // Attributs
    protected String account;
    protected double balance;

    // Constructeur
    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }

    // Méthode pour afficher les informations
    public void display() {
        System.out.println("Compte : " + account);
        System.out.println("Solde : " + balance);
    }
}