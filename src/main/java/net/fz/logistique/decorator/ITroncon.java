package net.fz.logistique.decorator;

import net.fz.logistique.model.Site;
import net.fz.logistique.strategy.PolitiqueTarifaire;

public interface ITroncon {
    Site getDepart();
    Site getArrivee();
    double getDistanceKm();
    PolitiqueTarifaire getPolitiqueTarifaire();
    void setPolitiqueTarifaire(PolitiqueTarifaire politiqueTarifaire);
    double calculerCout(double poidsKg);
    String getDescription();
}