package net.fz.logistique;

import net.fz.logistique.aspects.LoggingAspect;
import net.fz.logistique.decorator.ITroncon;
import net.fz.logistique.decorator.ManutentionSpecialeDecorator;
import net.fz.logistique.decorator.SuiviRenforceDecorator;
import net.fz.logistique.decorator.Troncon;
import net.fz.logistique.model.Colis;
import net.fz.logistique.model.Expedition;
import net.fz.logistique.model.Site;
import net.fz.logistique.model.TypeSite;
import net.fz.logistique.observer.ServiceClientObserver;
import net.fz.logistique.observer.TableauDeBordObserver;
import net.fz.logistique.security.AccesRefuseException;
import net.fz.logistique.security.Role;
import net.fz.logistique.security.SecurityContext;
import net.fz.logistique.security.Utilisateur;
import net.fz.logistique.strategy.AncienCalculateurAdapter;
import net.fz.logistique.strategy.AncienCalculateurTarif;
import net.fz.logistique.strategy.PolitiqueTarifaire;
import net.fz.logistique.strategy.TarifExpress;
import net.fz.logistique.strategy.TarifStandard;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. INITIALISATION DES SITES & COLIS ===");
        Site casa = new Site("CASA-01", "Casablanca", TypeSite.DEPOT);
        Site rabat = new Site("RBT-01", "Rabat", TypeSite.CENTRE_DE_TRI);
        Site kenitra = new Site("KEN-01", "Kénitra", TypeSite.POINT_RELAIS);

        Colis colis = new Colis("COLIS-2026-001", 10.0);

        System.out.println("\n=== 2. STRATEGY + ADAPTER + DECORATOR ===");
        ITroncon t1 = new Troncon(casa, rabat, 90.0, new TarifStandard());
        t1 = new SuiviRenforceDecorator(t1); // +3 DH

        PolitiqueTarifaire politiqueAdaptee = new AncienCalculateurAdapter(new AncienCalculateurTarif());
        ITroncon t2 = new Troncon(rabat, kenitra, 45.0, politiqueAdaptee);
        t2 = new ManutentionSpecialeDecorator(t2); // +7 DH

        Expedition exp = new Expedition("EXP-100", colis);
        TableauDeBordObserver tableauDeBord = new TableauDeBordObserver();
        ServiceClientObserver serviceClient = new ServiceClientObserver();

        exp.abonner(tableauDeBord);
        exp.abonner(serviceClient);

        exp.ajouterTroncon(t1);
        exp.ajouterTroncon(t2);
        System.out.printf("Coût total estimé (avec Adapter + Decorators) : %.2f DH%n", exp.estimerCout());

        // Changement dynamique de stratégie sur t2 vers TarifExpress
        t2.setPolitiqueTarifaire(new TarifExpress());
        System.out.printf("Nouveau coût total estimé (t2 passé en Express) : %.2f DH%n", exp.estimerCout());

        System.out.println("\n=== 3. CONTRÔLE D'ACCÈS AOP (CLIENT vs AGENT) ===");
        SecurityContext.setUtilisateur(new Utilisateur("client1", Role.CLIENT));
        try {
            exp.expedier();
        } catch (AccesRefuseException e) {
            System.out.println("Sécurité OK (CLIENT bloqué) : " + e.getMessage());
        }

        SecurityContext.setUtilisateur(new Utilisateur("agent_fatima", Role.AGENT));
        exp.expedier();

        System.out.println("\n=== 4. VERROUILLAGE D'ÉTAT (EN TRANSIT) ===");
        try {
            exp.ajouterTroncon(new Troncon(kenitra, rabat, 45.0, new TarifStandard()));
        } catch (IllegalStateException e) {
            System.out.println("État OK (modification refusée en transit) : " + e.getMessage());
        }

        try {
            exp.expedier();
        } catch (IllegalStateException e) {
            System.out.println("État OK (double expédition refusée) : " + e.getMessage());
        }

        System.out.println("\n=== 5. DÉSABONNEMENT OBSERVER & LIVRAISON ===");
        exp.desabonner(serviceClient);
        exp.confirmerLivraison();

        SecurityContext.clear();

        System.out.println("\n=== 6. RÉSUMÉ JOURNALISATION AOP ===");
        System.out.println("Nombre d'entrées de log enregistrées : " + LoggingAspect.getLogs().size());
    }
}