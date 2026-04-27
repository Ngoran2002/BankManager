package bankmanager;

/**
 * COD — Certificat de Dépôt (Certificate of Deposit).
 *
 * Hérite de BankAccount et ajoute deux attributs supplémentaires :
 * - maturityDate  : date d'échéance du certificat
 * - penaltyRate   : taux de pénalité en cas de retrait anticipé
 */
public class COD extends BankAccount {

    /** Date d'échéance du certificat (format : JJ/MM/AAAA) */
    private String maturityDate;

    /** Taux de pénalité pour retrait anticipé (ex: 0.02 = 2%) */
    private double penaltyRate;

    // -------------------------------------------------------
    // Constructeurs
    // -------------------------------------------------------

    /** Constructeur par défaut */
    public COD() {
        super();
    }

    /**
     * Constructeur avec paramètres.
     *
     * @param account      numéro de compte
     * @param balance      montant déposé
     * @param maturityDate date d'échéance
     * @param penaltyRate  taux de pénalité
     */
    public COD(String account, double balance, String maturityDate, double penaltyRate) {
        super(account, balance);
        this.maturityDate = maturityDate;
        this.penaltyRate  = penaltyRate;
    }

    // -------------------------------------------------------
    // Getters & Setters
    // -------------------------------------------------------

    public String getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(String maturityDate) {
        this.maturityDate = maturityDate;
    }

    public double getPenaltyRate() {
        return penaltyRate;
    }

    public void setPenaltyRate(double penaltyRate) {
        this.penaltyRate = penaltyRate;
    }

    // -------------------------------------------------------
    // Affichage
    // -------------------------------------------------------

    /**
     * Affiche les informations du certificat de dépôt.
     */
    @Override
    public void displayInfo() {
        System.out.println("  Type             : Certificat de Dépôt (COD)");
        super.displayInfo();
        System.out.println("  Date d'échéance  : " + maturityDate);
        System.out.printf ("  Pénalité retrait : %.2f%%%n", penaltyRate * 100);
    }
}
