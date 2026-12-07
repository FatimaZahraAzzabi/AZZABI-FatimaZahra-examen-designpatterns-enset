package net.fz.logistique.decorator;

import net.fz.logistique.decorator.ITroncon;

public class SuiviRenforceDecorator extends OptionTronconDecorator {
    private static final double SUPPLEMENT = 3.0;

    public SuiviRenforceDecorator(ITroncon tronconDecore) {
        super(tronconDecore);
    }

    @Override
    public double calculerCout(double poidsKg) {
        return tronconDecore.calculerCout(poidsKg) + SUPPLEMENT;
    }

    @Override
    public String getDescription() {
        return tronconDecore.getDescription() + " + [Suivi renforcé : +3 DH]";
    }
}