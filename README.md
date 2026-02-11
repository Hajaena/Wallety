#  Wallety - Porte-monnaie Électronique

Application de gestion de porte-monnaie électronique avec support carte à puce Java Card et mode simulation.

## Fonctionnalités

- Initialisation et consultation du solde
- Crédit du compte
- Débit du compte avec vérification du solde
- Authentification sécurisée par code PIN
- Interface graphique moderne et intuitive
- Support carte à puce Java Card ou mode simulation

## Architecture

### Applet (Carte à puce)
- Package `card.wallet`
  - `ApduSpec` : Constantes et spécifications APDU
  - `WalletApplet` : Logique métier de la carte

### Application hôte (Client)
- `com.wallet.application` : Interface `WalletClient`
- `com.wallet.infrastructure` : Implémentations
  - `MockWalletClient` : Mode simulation sans carte
  - `SmartcardWalletClient` : Communication avec carte à puce
- `com.wallet.ui` : Interface graphique Swing
  - `AppTheme` : Thème et styles
  - `IconFactory` : Icônes vectorielles
  - `LoginPanel` : Écran de connexion
  - `WalletPanel` : Écran principal
  - `WalletFrame` : Fenêtre principale
- `com.wallet.app` : Point d'entrée `Main`
- `com.wallet.shared` : Utilitaires (`Result`, `Formatters`)

## Démarrage rapide

### Mode Simulation (sans carte)
```bash
cd app
javac -encoding UTF-8 com/wallet/app/Main.java com/wallet/ui/*.java \
  com/wallet/infrastructure/*.java com/wallet/application/*.java \
  com/wallet/shared/*.java
java com.wallet.app.Main
```

### Utilisateurs de démonstration

| Utilisateur | PIN  | Solde initial |
|-------------|------|---------------|
| Giovanni    | 0000 | 4 200 Ar      |
| Hajaina     | 1111 | 3 300 Ar      |
| Ny Ranto    | 2222 | 5 000 Ar      |
| Rica        | 3333 | 3 200 Ar      |

### Guide d'utilisation

#### Connexion
1. Sélectionnez un utilisateur dans la liste déroulante
2. Saisissez le code PIN à 4 chiffres
3. Cliquez sur **« Se connecter »**

#### Opérations disponibles
- **Consulter le solde** : Affiché automatiquement après connexion
- **Actualiser** : Rafraîchir le solde actuel
- **Créditer** : Ajouter un montant au compte
- **Débiter** : Retirer un montant (vérifie le solde disponible)
- **Se déconnecter** : Fermer la session

### Limites et contraintes

#### Mode simulation (Mock)
- Montants et soldes gérés en `int` Java (jusqu'à 2 147 483 647)
- Aucune limite matérielle

#### Mode carte à puce
- **Solde** : Stocké sur 2 octets (maximum 32 767 Ar)
- **Crédit** : Refusé si dépasse la limite de 32 767 Ar
- **Débit** : Peut être fractionné mais limité par le solde disponible

## Utilisation avec carte à puce

### 1. Préparation de l'applet
```bash
# Compiler l'applet avec le Java Card SDK
javac -classpath <SDK_PATH>/api.jar applet/card/wallet/*.java

# Convertir en fichier .cap avec l'outil converter
# Charger l'applet sur la carte avec AID: 11 22 33 44 55 66
```

### 2. Configuration du client

Modifier `Main.java` pour utiliser `SmartcardWalletClient` :
```java
WalletClient client = new SmartcardWalletClient();
```

### 3. Lancement
```bash
cd app
javac -encoding UTF-8 com/wallet/app/Main.java com/wallet/ui/*.java \
  com/wallet/infrastructure/*.java com/wallet/application/*.java \
  com/wallet/shared/*.java
java com.wallet.app.Main
```

## Spécification APDU

### Codes de classe et instructions

| Type        | Valeur | Description                    |
|-------------|--------|--------------------------------|
| CLA         | `0xC0` | Classe de commandes            |
| INS_VERIFY  | `0x10` | Vérifier le code PIN           |
| INS_BALANCE | `0x20` | Obtenir le solde (2 octets)    |
| INS_CREDIT  | `0x30` | Créditer le compte             |
| INS_DEBIT   | `0x40` | Débiter le compte              |
| INS_TRIES   | `0x50` | Essais PIN restants            |

### Format des réponses

- **Succès** : `SW = 0x9000`
- **Erreur** : Codes d'erreur spécifiques selon l'opération

## Règles de validation

- ✓ Montants strictement positifs
- ✓ Authentification PIN obligatoire avant toute opération
- ✓ Vérification du solde avant débit
- ✓ Messages d'erreur clairs et explicites
- ✓ Confirmation pour les opérations de débit

## Technologies utilisées

- **Java Card** : Développement d'applet pour carte à puce
- **Java Swing** : Interface graphique utilisateur
- **Java Smart Card I/O** : Communication PC-carte

## Licence

Projet académique - JavaCard Wallet

---
