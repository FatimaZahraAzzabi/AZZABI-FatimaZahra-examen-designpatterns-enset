package net.fz.logistique.state;

import net.fz.logistique.model.Expedition;
import net.fz.logistique.decorator.ITroncon;

public class EtatLivree implements EtatExpedition {
    @Override public String getNomEtat() { return "Livrée"; }
    @Override public void ajouterTroncon(Expedition expedition, ITroncon troncon) { throw new IllegalStateException("Action refusée : l'expédition est déjà livrée."); }
    @Override public void retirerTroncon(Expedition expedition, ITroncon troncon) { throw new IllegalStateException("Action refusée : l'expédition est déjà livrée."); }
    @Override public void expedier(Expedition expedition) { throw new IllegalStateException("Action refusée : l'expédition est déjà livrée."); }
    @Override public void confirmerLivraison(Expedition expedition) { throw new IllegalStateException("Action refusée : la livraison est déjà confirmée."); }
}
