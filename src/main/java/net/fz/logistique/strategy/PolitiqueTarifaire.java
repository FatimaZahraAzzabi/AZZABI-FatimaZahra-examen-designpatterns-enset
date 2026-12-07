package net.fz.logistique.strategy;

public interface PolitiqueTarifaire {
    double calculerCout(double poidsKg, double distanceKm);
    String getNomPolitique();
}
