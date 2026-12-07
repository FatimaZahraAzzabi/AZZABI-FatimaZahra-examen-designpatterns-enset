package net.fz.logistique.state;

import net.fz.logistique.model.Expedition;
import net.fz.logistique.decorator.ITroncon;

public class EtatEnTransit implements EtatExpedition {
    @Override public String getNomEtat() { return "En transit"; }
    @Override public void ajouterTroncon(Expedition expedition, ITroncon troncon) { throw new IllegalStateException("Action refusée : itinéraire verrouillé en transit."); }
    @Override public void retirerTroncon(Expedition expedition, ITroncon troncon) { throw new IllegalStateException("Action refusée : itinéraire verrouillé en transit."); }
    @Override public void expedier(Expedition expedition) { throw new IllegalStateException("Action refusée : l'expédition est déjà en transit."); }
    @Override public void confirmerLivraison(Expedition expedition) { expedition.changerEtat(new EtatLivree()); }
}
