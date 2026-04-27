package bankmanager;

/**
 * Main — Point d'entrée de l'application BankManager.
 *
 * Démontre :
 *  - La création d'instances des 3 classes enfants
 *  - L'accès (lecture et écriture) aux attributs account et balance
 *  - L'héritage : chaque objet accède aux attributs de BankAccount
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         BANK MANAGER - Exercice 4        ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // -------------------------------------------------------
        // 1. Créer une instance de CheckingAccount (Compte Courant)
        // -------------------------------------------------------
        CheckingAccount checking = new CheckingAccount();

        // Définir les attributs hérités (account, balance) + spécifique (limit)
        checking.setAccount("CC-2024-001");
        checking.setBalance(500000);
        checking.setLimit(100000);

        System.out.println("── Compte 1 ──────────────────────────────");
        checking.displayInfo();

        // Lire les attributs account et balance
        System.out.println("\n  [Accès direct aux attributs hérités]");
        System.out.println("  account → " + checking.getAccount());
        System.out.println("  balance → " + checking.getBalance() + " FCFA");

        // -------------------------------------------------------
        // 2. Créer une instance de SavingsAccount (Compte Épargne)
        // -------------------------------------------------------
        SavingsAccount savings = new SavingsAccount();

        // Définir les attributs
        savings.setAccount("CE-2024-002");
        savings.setBalance(1500000);
        savings.setInterestRate(0.045); // 4.5%

        System.out.println("\n── Compte 2 ──────────────────────────────");
        savings.displayInfo();

        // Lire les attributs account et balance
        System.out.println("\n  [Accès direct aux attributs hérités]");
        System.out.println("  account → " + savings.getAccount());
        System.out.println("  balance → " + savings.getBalance() + " FCFA");

        // -------------------------------------------------------
        // 3. Créer une instance de COD (Certificat de Dépôt)
        // -------------------------------------------------------
        COD cod = new COD();

        // Définir les attributs
        cod.setAccount("COD-2024-003");
        cod.setBalance(3000000);
        cod.setMaturityDate("27/04/2027");
        cod.setPenaltyRate(0.02); // 2%

        System.out.println("\n── Compte 3 ──────────────────────────────");
        cod.displayInfo();

        // Lire les attributs account et balance
        System.out.println("\n  [Accès direct aux attributs hérités]");
        System.out.println("  account → " + cod.getAccount());
        System.out.println("  balance → " + cod.getBalance() + " FCFA");

        // -------------------------------------------------------
        // 4. Modifier les attributs account et balance (setter)
        // -------------------------------------------------------
        System.out.println("\n── Mise à jour du solde ──────────────────");
        System.out.println("  Ancien solde (CC-2024-001) : " + checking.getBalance() + " FCFA");
        checking.setBalance(750000); // dépôt de 250 000 FCFA
        System.out.println("  Nouveau solde (CC-2024-001): " + checking.getBalance() + " FCFA");

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║  Fin du programme BankManager            ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
