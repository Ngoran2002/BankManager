package bankmanager;

/**
 * CheckingAccount — Compte courant.
 *
 * Hérite de BankAccount et ajoute un attribut supplémentaire :
 * - limit : le découvert autorisé (montant maximum que le solde peut descendre en dessous de 0)
 */
public class CheckingAccount extends BankAccount {

    /** Limite de découvert autorisé */
    private double limit;

    // -------------------------------------------------------
    // Constructeurs
    // -------------------------------------------------------

    /** Constructeur par défaut */
    public CheckingAccount() {
        super(); // appel du constructeur parent
    }

    /**
     * Constructeur avec paramètres.
     *
     * @param account numéro de compte
     * @param balance solde initial
     * @param limit   découvert autorisé
     */
    public CheckingAccount(String account, double balance, double limit) {
        super(account, balance); // initialise account et balance via le parent
        this.limit = limit;
    }

    // -------------------------------------------------------
    // Getter & Setter
    // -------------------------------------------------------

    public double getLimit() {
        return limit;
    }

    public void setLimit(double limit) {
        this.limit = limit;
    }

    // -------------------------------------------------------
    // Affichage
    // -------------------------------------------------------

    /**
     * Affiche les informations du compte courant.
     * Appelle displayInfo() du parent puis ajoute l'attribut spécifique.
     */
    @Override
    public void displayInfo() {
        System.out.println("  Type             : Compte Courant (CheckingAccount)");
        super.displayInfo(); // affiche account et balance
        System.out.printf ("  Limite découvert : %.2f FCFA%n", limit);
    }
}
