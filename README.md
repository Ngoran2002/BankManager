# 🏦 BankManager — Gestionnaire de Banque

Projet Java orienté objet avec héritage — **Exercice 4**.

---

## 📌 Description

`BankManager` modélise un système bancaire simple basé sur l'**héritage** en Java :

- Une classe parente `BankAccount` avec les attributs communs
- Trois classes enfants qui héritent de `BankAccount` et ajoutent leurs propres attributs

---

## 🏗️ Structure du projet

```
BankManager/
├── src/
│   └── bankmanager/
│       ├── BankAccount.java       # Classe parente (account, balance)
│       ├── CheckingAccount.java   # Compte courant  (+ limit)
│       ├── SavingsAccount.java    # Compte épargne  (+ interestRate)
│       ├── COD.java               # Certificat dépôt (+ maturityDate, penaltyRate)
│       └── Main.java              # Point d'entrée
├── out/                           # Bytecode compilé (généré automatiquement)
├── .gitignore
└── README.md
```

---

## 🗂️ Diagramme d'héritage

```
           BankAccount
          (account, balance)
               |
    ┌──────────┼──────────┐
    │          │          │
CheckingAccount  SavingsAccount   COD
  (+ limit)   (+ interestRate)  (+ maturityDate, penaltyRate)
```

---

## 🗂️ Classes

### `BankAccount` — Classe parente

| Attribut  | Type     | Description            |
|-----------|----------|------------------------|
| `account` | `String` | Numéro de compte       |
| `balance` | `double` | Solde du compte (FCFA) |

**Méthodes :** getters/setters, `displayInfo()`, `toString()`

---

### `CheckingAccount` — Compte Courant *(hérite de BankAccount)*

| Attribut | Type     | Description              |
|----------|----------|--------------------------|
| `limit`  | `double` | Découvert autorisé (FCFA)|

---

### `SavingsAccount` — Compte Épargne *(hérite de BankAccount)*

| Attribut       | Type     | Description               |
|----------------|----------|---------------------------|
| `interestRate` | `double` | Taux d'intérêt annuel (%) |

---

### `COD` — Certificat de Dépôt *(hérite de BankAccount)*

| Attribut       | Type     | Description                    |
|----------------|----------|--------------------------------|
| `maturityDate` | `String` | Date d'échéance (JJ/MM/AAAA)   |
| `penaltyRate`  | `double` | Taux de pénalité retrait anticipé |

---

## 💻 Exemple de sortie

```
╔══════════════════════════════════════════╗
║         BANK MANAGER - Exercice 4        ║
╚══════════════════════════════════════════╝

── Compte 1 ──────────────────────────────
  Type             : Compte Courant (CheckingAccount)
  Numéro de compte : CC-2024-001
  Solde            : 500000.00 FCFA
  Limite découvert : 100000.00 FCFA

  [Accès direct aux attributs hérités]
  account → CC-2024-001
  balance → 500000.0 FCFA

── Compte 2 ──────────────────────────────
  Type             : Compte Épargne (SavingsAccount)
  Numéro de compte : CE-2024-002
  Solde            : 1500000.00 FCFA
  Taux d'intérêt   : 4.50%

── Compte 3 ──────────────────────────────
  Type             : Certificat de Dépôt (COD)
  Numéro de compte : COD-2024-003
  Solde            : 3000000.00 FCFA
  Date d'échéance  : 27/04/2027
  Pénalité retrait : 2.00%

── Mise à jour du solde ──────────────────
  Ancien solde (CC-2024-001) : 500000.0 FCFA
  Nouveau solde (CC-2024-001): 750000.0 FCFA
```

---

## ▶️ Compilation et exécution

```bash
# 1. Cloner le dépôt
git clone https://github.com/<votre-username>/BankManager.git
cd BankManager

# 2. Compiler
mkdir -p out
javac -d out src/bankmanager/*.java

# 3. Exécuter
java -cp out bankmanager.Main
```

---

## 👤 Auteur

Projet réalisé dans le cadre d'un exercice Java — Programmation Orientée Objet & Héritage.
