package net.fz.logistique.decorator;

import net.fz.logistique.decorator.ITroncon;
import net.fz.logistique.model.Site;
import net.fz.logistique.strategy.PolitiqueTarifaire;

public abstract class OptionTronconDecorator implements ITroncon {
    protected final ITroncon tronconDecore;

    public OptionTronconDecorator(ITroncon tronconDecore) {
        if (tronconDecore == null) {
            throw new IllegalArgumentException("Le tronçon décoré ne peut pas être null.");
        }
        this.tronconDecore = tronconDecore;
    }

    @Override
    public Site getDepart() {
        return tronconDecore.getDepart();
    }

    @Override
    public Site getArrivee() {
        return tronconDecore.getArrivee();
    }

    @Override
    public double getDistanceKm() {
        return tronconDecore.getDistanceKm();
    }

    @Override
    public PolitiqueTarifaire getPolitiqueTarifaire() {
        return tronconDecore.getPolitiqueTarifaire();
    }

    @Override
    public void setPolitiqueTarifaire(PolitiqueTarifaire politiqueTarifaire) {
        tronconDecore.setPolitiqueTarifaire(politiqueTarifaire);
    }
}