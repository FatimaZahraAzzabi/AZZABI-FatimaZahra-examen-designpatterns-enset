package net.fz.logistique.model;

import net.fz.logistique.observer.ObservateurExpedition;
import net.fz.logistique.state.EtatExpedition;
import net.fz.logistique.state.EtatPreparation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.fz.logistique.decorator.ITroncon;

public class Expedition {
    private final String code;
    private final Colis colis;
    private final List<ITroncon> itineraire = new ArrayList<>();
    private final List<ObservateurExpedition> observateurs = new ArrayList<>();
    private EtatExpedition etat;

    public Expedition(String code, Colis colis) {
        if (code == null || code.isBlank()) throw new IllegalArgumentException("Le code de l'expédition est obligatoire.");
        if (colis == null) throw new IllegalArgumentException("Le colis est obligatoire.");
        this.code = code;
        this.colis = colis;
        this.etat = new EtatPreparation();
    }

    public void abonner(ObservateurExpedition observateur) {
        if (observateur != null && !observateurs.contains(observateur)) observateurs.add(observateur);
    }

    public void desabonner(ObservateurExpedition observateur) {
        observateurs.remove(observateur);
    }

    private void notifierObservateurs(String ancienEtat, String nouvelEtat) {
        for (ObservateurExpedition obs : new ArrayList<>(observateurs)) {
            obs.actualiser(this, ancienEtat, nouvelEtat);
        }
    }

    public void changerEtat(EtatExpedition nouvelEtat) {
        String ancien = this.etat.getNomEtat();
        this.etat = nouvelEtat;
        notifierObservateurs(ancien, nouvelEtat.getNomEtat());
    }

    public void ajouterTroncon(ITroncon troncon) { etat.ajouterTroncon(this, troncon); }
    public void retirerTroncon(ITroncon troncon) { etat.retirerTroncon(this, troncon); }
    public void expedier() { etat.expedier(this); }
    public void confirmerLivraison() { etat.confirmerLivraison(this); }

    public void ajouterTronconInterne(ITroncon troncon) {
        if (troncon == null) throw new IllegalArgumentException("Le tronçon ne peut pas être null.");
        if (!itineraire.isEmpty()) {
            ITroncon dernier = itineraire.get(itineraire.size() - 1);
            if (!dernier.getArrivee().equals(troncon.getDepart())) {
                throw new IllegalArgumentException("Continuité rompue : le départ (" + troncon.getDepart().getNom() + ") doit correspondre à l'arrivée précédente (" + dernier.getArrivee().getNom() + ").");
            }
        }
        itineraire.add(troncon);
    }

    public void retirerTronconInterne(ITroncon troncon) {
        if (!itineraire.isEmpty() && !itineraire.get(itineraire.size() - 1).equals(troncon)) {
            throw new IllegalArgumentException("Seul le dernier tronçon peut être retiré pour préserver la continuité.");
        }
        itineraire.remove(troncon);
    }

    public boolean estItineraireValide() {
        if (itineraire.isEmpty()) return false;
        for (int i = 0; i < itineraire.size() - 1; i++) {
            if (!itineraire.get(i).getArrivee().equals(itineraire.get(i + 1).getDepart())) return false;
        }
        return true;
    }

    public double estimerCout() {
        if (!estItineraireValide()) throw new IllegalStateException("Impossible d'estimer le coût : l'itinéraire n'est pas valide.");
        double total = 0.0;
        for (ITroncon t : itineraire) total += t.calculerCout(colis.getPoidsKg());
        return total;
    }

    public String getCode() { return code; }
    public Colis getColis() { return colis; }
    public List<ITroncon> getItineraire() { return Collections.unmodifiableList(itineraire); }
    public EtatExpedition getEtat() { return etat; }
}
