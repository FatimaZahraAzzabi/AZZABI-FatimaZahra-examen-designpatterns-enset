package net.fz.logistique.strategy;

public class AncienCalculateurTarif {
    public int prixCentimes(int poidsGrammes, double distanceKm) {
        double montantDh = 4.0 + (0.07 * distanceKm) + (1.20 * (poidsGrammes / 1000.0));
        return (int) Math.round(montantDh * 100);
    }
}
