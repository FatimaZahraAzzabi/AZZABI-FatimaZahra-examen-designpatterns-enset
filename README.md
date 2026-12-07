# Gestion des Expéditions Logistiques — Design Patterns, AOP & JavaFX

Application Java 17 de gestion des expéditions et de tarification logistique développée dans le cadre du module de Génie Logiciel / Design Patterns à l'**ENSET Mohammedia** (filière **GLSID**). Le projet combine plusieurs patrons de conception comportementaux et structurels, la programmation orientée aspect (AspectJ) pour la journalisation et le contrôle d'accès, ainsi qu'une interface graphique JavaFX et une suite de tests unitaires JUnit 5.

---

## Architecture du projet

Le code source est organisé sous le package racine `net.fz.logistique` :

* `net.fz.logistique.model` : entités métier (`Expedition`, `Colis`, `Site`, `TypeSite`).
* `net.fz.logistique.strategy` : politiques tarifaires (`PolitiqueTarifaire`, `TarifStandard`, `TarifExpress`, `AncienCalculateurTarif`, `AncienCalculateurAdapter`).
* `net.fz.logistique.decorator` : tronçons d'itinéraire et options cumulables (`ITroncon`, `Troncon`, `SuiviRenforceDecorator`, `ManutentionSpecialeDecorator`).
* `net.fz.logistique.state` : cycle de vie d'une expédition (`EtatExpedition`, `EtatPreparation`, `EtatEnTransit`, `EtatLivree`).
* `net.fz.logistique.observer` : notification des changements d'état (`ObservateurExpedition`, `TableauDeBordObserver`, `ServiceClientObserver`).
* `net.fz.logistique.patterns_bonus` : fabrique de politiques tarifaires (`PolitiqueTarifaireFactory`).
* `net.fz.logistique.security` : gestion du contexte utilisateur et des rôles (`Role`, `Utilisateur`, `SecurityContext`, `AccesRefuseException`).
* `net.fz.logistique.aspects` : aspects transverses tissés par AspectJ (`LoggingAspect`, `SecurityAspect`).
* `net.fz.logistique.ui` : interface graphique JavaFX (`LogistiqueApp`).
* `net.fz.logistique` : point d'entrée console de démonstration (`Main`).

---

## Design Patterns & Aspects implémentés

### 1. Strategy & Adapter (`net.fz.logistique.strategy` & `PolitiqueTarifaireFactory`)
* **Strategy** : `PolitiqueTarifaire` définit l'algorithme de calcul du coût d'un tronçon selon la distance et le poids du colis (`TarifStandard`, `TarifExpress`), modifiable dynamiquement à l'exécution.
* **Adapter** : `AncienCalculateurAdapter` adapte l'interface legacy `AncienCalculateurTarif` (qui travaille en centimes) vers `PolitiqueTarifaire` (en dirhams).
* **Factory** : `PolitiqueTarifaireFactory` instancie la politique tarifaire correspondant à un identifiant (`STANDARD`, `EXPRESS`, `HERITE` / `ANCIEN`).

### 2. Decorator (`net.fz.logistique.decorator`)
* `Troncon` représente un segment d'itinéraire entre deux `Site` (`DEPOT`, `CENTRE_DE_TRI`, `POINT_RELAIS`).
* `SuiviRenforceDecorator` et `ManutentionSpecialeDecorator` implémentent `ITroncon` et enrichissent dynamiquement la description et le coût d'un tronçon de manière cumulable.

### 3. State (`net.fz.logistique.state`)
* Le cycle de vie d'une `Expedition` est géré par `EtatPreparation`, `EtatEnTransit` et `EtatLivree`.
* Chaque état contrôle les opérations autorisées (`ajouterTroncon`, `retirerTroncon`, `expedier`, `confirmerLivraison`) et lève une `IllegalStateException` en cas de transition ou de modification interdite.

### 4. Observer (`net.fz.logistique.observer`)
* `Expedition` maintient une liste d'abonnés (`ObservateurExpedition`) et les notifie lors de chaque changement d'état (`changerEtat`).
* `TableauDeBordObserver` et `ServiceClientObserver` réagissent aux transitions ; l'abonnement peut être ajusté dynamiquement (`abonner` / `desabonner`).

### 5. Programmation Orientée Aspect — AspectJ (`net.fz.logistique.aspects`)
* **`LoggingAspect`** : intercepte l'exécution des méthodes métier via un conseil `around` et enregistre les traces accessibles via `LoggingAspect.getLogs()`.
* **`SecurityAspect`** : applique un contrôle d'accès basé sur le rôle courant dans `SecurityContext` (`Role.AGENT` vs `Role.CLIENT`) sur les actions sensibles (`expedier`, `confirmerLivraison`), levant `AccesRefuseException` si le rôle n'est pas autorisé.

---

## Prérequis techniques

* **JDK** : Java 17 (compilation `javac` et exécution cible Java 17).
* **Build & dépendances** : Apache Maven 3.8+.
* **Bibliothèques gérées par Maven** : AspectJ (`1.9.21` pour `aspectjrt` / `aspectjweaver`, plugin `aspectj-maven-plugin` `1.15.0`), JavaFX (`17.0.10`), JUnit 5 (`5.10.2`).

---


