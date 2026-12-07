package net.fz.logistique.model;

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
