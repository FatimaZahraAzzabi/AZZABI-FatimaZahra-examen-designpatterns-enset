package net.fz.logistique.state;

import net.fz.logistique.model.Expedition;
import net.fz.logistique.decorator.ITroncon;


public class EtatPreparation implements EtatExpedition {
    @Override public String getNomEtat() { return "En préparation"; }
    @Override public void ajouterTroncon(Expedition expedition, ITroncon troncon) { expedition.ajouterTronconInterne(troncon); }
    @Override public void retirerTroncon(Expedition expedition, ITroncon troncon) { expedition.retirerTronconInterne(troncon); }

    @Override
    public void expedier(Expedition expedition) {
        if (!expedition.estItineraireValide()) {
            throw new IllegalStateException("Impossible d'expédier : l'itinéraire est vide ou discontinu.");
        }
        expedition.changerEtat(new EtatEnTransit());
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new IllegalStateException("Action refusée : impossible de confirmer la livraison d'une expédition encore en préparation.");
    }
}
