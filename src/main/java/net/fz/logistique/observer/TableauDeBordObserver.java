package net.fz.logistique.observer;

import net.fz.logistique.model.Expedition;
import java.util.ArrayList;
import java.util.List;

public class TableauDeBordObserver implements ObservateurExpedition {
    private final List<String> notifications = new ArrayList<>();

    @Override
    public void actualiser(Expedition expedition, String ancienEtat, String nouvelEtat) {
        String msg = "[TABLEAU DE BORD] Expédition " + expedition.getCode() + " (Colis: " + expedition.getColis().getReference() + ") : " + ancienEtat + " -> " + nouvelEtat;
        notifications.add(msg);
        System.out.println(msg);
    }

    public List<String> getNotifications() { return notifications; }
}
