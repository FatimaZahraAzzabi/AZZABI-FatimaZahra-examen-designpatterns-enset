package net.fz.logistique.decorator;

import net.fz.logistique.decorator.ITroncon;

public class ManutentionSpecialeDecorator extends OptionTronconDecorator {
    private static final double SUPPLEMENT = 7.0;

    public ManutentionSpecialeDecorator(ITroncon tronconDecore) {
        super(tronconDecore);
    }

    @Override
    public double calculerCout(double poidsKg) {
        return tronconDecore.calculerCout(poidsKg) + SUPPLEMENT;
    }

    @Override
    public String getDescription() {
        return tronconDecore.getDescription() + " + [Manutention spéciale : +7 DH]";
    }
}
