package net.fz.logistique.patterns_bonus;

import net.fz.logistique.strategy.AncienCalculateurAdapter;
import net.fz.logistique.strategy.AncienCalculateurTarif;
import net.fz.logistique.strategy.PolitiqueTarifaire;
import net.fz.logistique.strategy.TarifExpress;
import net.fz.logistique.strategy.TarifStandard;

public class PolitiqueTarifaireFactory {
    public static PolitiqueTarifaire creerPolitique(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Le type de politique ne peut pas être null.");
        }
        switch (type.toUpperCase()) {
            case "STANDARD":
                return new TarifStandard();
            case "EXPRESS":
                return new TarifExpress();
            case "HERITE":
            case "ANCIEN":
                return new AncienCalculateurAdapter(new AncienCalculateurTarif());
            default:
                throw new IllegalArgumentException("Politique inconnue : " + type);
        }
    }
}