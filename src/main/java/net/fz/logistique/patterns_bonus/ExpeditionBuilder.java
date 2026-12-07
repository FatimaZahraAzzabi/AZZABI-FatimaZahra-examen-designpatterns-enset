package net.fz.logistique.patterns_bonus;

import net.fz.logistique.decorator.*;
import net.fz.logistique.model.*;
import net.fz.logistique.observer.ObservateurExpedition;
import net.fz.logistique.strategy.PolitiqueTarifaire;
import java.util.*;

public class ExpeditionBuilder {
    private String code;
    private Colis colis;
    private final List<ITroncon> troncons = new ArrayList<>();
    private final List<ObservateurExpedition> observateurs = new ArrayList<>();

    public ExpeditionBuilder setCode(String code) { this.code = code; return this; }
    public ExpeditionBuilder setColis(String reference, double poidsKg) { this.colis = new Colis(reference, poidsKg); return this; }

    public ExpeditionBuilder ajouterTroncon(Site depart, Site arrivee, double distanceKm,
                                            PolitiqueTarifaire politique,
                                            boolean suiviRenforce, boolean manutentionSpeciale) {
        ITroncon t = new Troncon(depart, arrivee, distanceKm, politique);
        if (suiviRenforce) t = new SuiviRenforceDecorator(t);
        if (manutentionSpeciale) t = new ManutentionSpecialeDecorator(t);
        troncons.add(t);
        return this;
    }

    public ExpeditionBuilder abonner(ObservateurExpedition obs) { observateurs.add(obs); return this; }

    public Expedition build() {
        Expedition expedition = new Expedition(code, colis);
        for (ObservateurExpedition obs : observateurs) expedition.abonner(obs);
        for (ITroncon t : troncons) expedition.ajouterTroncon(t);
        return expedition;
    }
}
