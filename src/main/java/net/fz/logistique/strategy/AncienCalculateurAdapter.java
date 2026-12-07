package net.fz.logistique.strategy;

public class AncienCalculateurAdapter implements PolitiqueTarifaire {
    private final AncienCalculateurTarif ancienCalculateur;

    public AncienCalculateurAdapter(AncienCalculateurTarif ancienCalculateur) {
        if (ancienCalculateur == null) throw new IllegalArgumentException("L'ancien calculateur ne peut pas être null.");
        this.ancienCalculateur = ancienCalculateur;
    }

    @Override
    public double calculerCout(double poidsKg, double distanceKm) {
        int poidsGrammes = (int) Math.round(poidsKg * 1000.0);
        int centimes = ancienCalculateur.prixCentimes(poidsGrammes, distanceKm);
        return centimes / 100.0;
    }

    @Override
    public String getNomPolitique() { return "Tarif Hérité (Adapter)"; }
}
