package net.fz.logistique.strategy;

public class TarifStandard implements PolitiqueTarifaire {
    @Override
    public double calculerCout(double poidsKg, double distanceKm) {
        return 5.0 + (0.08 * distanceKm) + (1.50 * poidsKg);
    }

    @Override
    public String getNomPolitique() { return "Tarif Standard"; }
}
