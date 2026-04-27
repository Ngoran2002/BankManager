package bankmanager;

/**
 * BankAccount — Classe parente représentant un compte bancaire générique.
 *
 * Tous les types de comptes (courant, épargne, COD) héritent de cette classe
 * et partagent les attributs communs : account et balance.
 */
public class BankAccount {

    // --- Attributs communs à tous les comptes ---

    /** Numéro du compte bancaire */
    private String account;

    /** Solde du compte en francs CFA */
    private double balance;

    // -------------------------------------------------------
    // Constructeurs
    // -------------------------------------------------------

    /** Constructeur par défaut */
    public BankAccount() {
    }

    /**
     * Constructeur avec paramètres.
     *
     * @param account numéro de compte
     * @param balance solde initial
     */
    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }

    // -------------------------------------------------------
    // Getters & Setters
    // -------------------------------------------------------

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // -------------------------------------------------------
    // Méthodes utilitaires
    // -------------------------------------------------------

    /**
     * Affiche les informations de base du compte.
     */
    public void displayInfo() {
        System.out.println("  Numéro de compte : " + account);
        System.out.printf ("  Solde            : %.2f FCFA%n", balance);
    }

    @Override
    public String toString() {
        return "BankAccount{account='" + account + "', balance=" + balance + "}";
    }
}
