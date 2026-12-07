package net.fz.logistique.observer;

import net.fz.logistique.model.Expedition;
import java.util.ArrayList;
import java.util.List;

public class ServiceClientObserver implements ObservateurExpedition {
    private final List<String> messagesEnvoyes = new ArrayList<>();

    @Override
    public void actualiser(Expedition expedition, String ancienEtat, String nouvelEtat) {
        String msg = "[INFO CLIENT] Bonjour, votre colis " + expedition.getColis().getReference() + " est désormais au statut : " + nouvelEtat + ".";
        messagesEnvoyes.add(msg);
        System.out.println(msg);
    }

    public List<String> getMessagesEnvoyes() { return messagesEnvoyes; }
}
