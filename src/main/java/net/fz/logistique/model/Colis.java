package net.fz.logistique.model;

public class Colis {
    private final String reference;
    private final double poidsKg;

    public Colis(String reference, double poidsKg) {
        if (reference == null || reference.isBlank()) throw new IllegalArgumentException("La référence du colis ne peut pas être vide.");
        if (poidsKg <= 0) throw new IllegalArgumentException("Le poids du colis doit être strictement positif.");
        this.reference = reference;
        this.poidsKg = poidsKg;
    }

    public String getReference() { return reference; }
    public double getPoidsKg() { return poidsKg; }

    @Override
    public String toString() { return "Colis{ref='" + reference + "', poids=" + poidsKg + " kg}"; }
}
