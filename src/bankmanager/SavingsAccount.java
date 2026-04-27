package bankmanager;

/**
 * SavingsAccount — Compte d'épargne.
 *
 * Hérite de BankAccount et ajoute un attribut supplémentaire :
 * - interestRate : le taux d'intérêt annuel appliqué au solde
 */
public class SavingsAccount extends BankAccount {

    /** Taux d'intérêt annuel (ex: 0.05 = 5%) */
    private double interestRate;

    // -------------------------------------------------------
    // Constructeurs
    // -------------------------------------------------------

    /** Constructeur par défaut */
    public SavingsAccount() {
        super();
    }

    /**
     * Constructeur avec paramètres.
     *
     * @param account      numéro de compte
     * @param balance      solde initial
     * @param interestRate taux d'intérêt annuel
     */
    public SavingsAccount(String account, double balance, double interestRate) {
        super(account, balance);
        this.interestRate = interestRate;
    }

    // -------------------------------------------------------
    // Getter & Setter
    // -------------------------------------------------------

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // -------------------------------------------------------
    // Affichage
    // -------------------------------------------------------

    /**
     * Affiche les informations du compte d'épargne.
     */
    @Override
    public void displayInfo() {
        System.out.println("  Type             : Compte Épargne (SavingsAccount)");
        super.displayInfo();
        System.out.printf ("  Taux d'intérêt   : %.2f%%%n", interestRate * 100);
    }
}
