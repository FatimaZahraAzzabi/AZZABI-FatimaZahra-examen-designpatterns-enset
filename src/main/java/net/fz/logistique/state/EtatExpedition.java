package net.fz.logistique.state;

import net.fz.logistique.model.Expedition;
import net.fz.logistique.decorator.ITroncon;

public interface EtatExpedition {
    String getNomEtat();
    void ajouterTroncon(Expedition expedition, ITroncon troncon);
    void retirerTroncon(Expedition expedition, ITroncon troncon);
    void expedier(Expedition expedition);
    void confirmerLivraison(Expedition expedition);
}
