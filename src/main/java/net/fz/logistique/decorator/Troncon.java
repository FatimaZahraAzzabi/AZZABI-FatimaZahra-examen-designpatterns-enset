package net.fz.logistique.decorator;

import net.fz.logistique.model.Site;
import net.fz.logistique.strategy.PolitiqueTarifaire;

public class Troncon implements ITroncon {
    private final Site depart;
    private final Site arrivee;
    private final double distanceKm;
    private PolitiqueTarifaire politiqueTarifaire;

    public Troncon(Site depart, Site arrivee, double distanceKm, PolitiqueTarifaire politiqueTarifaire) {
        if (depart == null || arrivee == null) {
            throw new IllegalArgumentException("Les sites de départ et d'arrivée sont obligatoires.");
        }
        if (depart.equals(arrivee)) {
            throw new IllegalArgumentException("Le site de départ et d'arrivée doivent être différents.");
        }
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("La distance d'un tronçon doit être strictement positive.");
        }
        if (politiqueTarifaire == null) {
            throw new IllegalArgumentException("La politique tarifaire est obligatoire.");
        }
        this.depart = depart;
        this.arrivee = arrivee;
        this.distanceKm = distanceKm;
        this.politiqueTarifaire = politiqueTarifaire;
    }

    @Override
    public Site getDepart() {
        return depart;
    }

    @Override
    public Site getArrivee() {
        return arrivee;
    }

    @Override
    public double getDistanceKm() {
        return distanceKm;
    }

    @Override
    public PolitiqueTarifaire getPolitiqueTarifaire() {
        return politiqueTarifaire;
    }

    @Override
    public void setPolitiqueTarifaire(PolitiqueTarifaire politiqueTarifaire) {
        if (politiqueTarifaire == null) {
            throw new IllegalArgumentException("La politique tarifaire ne peut pas être null.");
        }
        this.politiqueTarifaire = politiqueTarifaire;
    }

    @Override
    public double calculerCout(double poidsKg) {
        return politiqueTarifaire.calculerCout(poidsKg, distanceKm);
    }

    @Override
    public String getDescription() {
        return depart.getNom() + " -> " + arrivee.getNom() + " (" + distanceKm + " km, " + politiqueTarifaire.getNomPolitique() + ")";
    }
}