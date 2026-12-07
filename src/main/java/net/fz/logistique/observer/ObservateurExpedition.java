package net.fz.logistique.observer;

import net.fz.logistique.model.Expedition;

public interface ObservateurExpedition {
    void actualiser(Expedition expedition, String ancienEtat, String nouvelEtat);
}
