package net.fz.logistique.ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import net.fz.logistique.aspects.LoggingAspect;
import net.fz.logistique.decorator.*;
import net.fz.logistique.model.*;
import net.fz.logistique.patterns_bonus.PolitiqueTarifaireFactory;
import net.fz.logistique.security.*;
import net.fz.logistique.strategy.PolitiqueTarifaire;
import java.util.*;

public class LogistiqueApp extends Application {
    private Expedition expeditionCourante;
    private final Map<String, Site> sitesMap = new HashMap<>();
    private final ObservableList<String> tronconsListItems = FXCollections.observableArrayList();
    private final TextArea consoleArea = new TextArea();
    private Label lblEtat;
    private Label lblCoutTotal;

    @Override
    public void start(Stage primaryStage) {
        initSites();
        initExpeditionParDefaut();

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));

        HBox topBar = new HBox(15);
        topBar.setPadding(new Insets(10));
        topBar.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 6;");

        Label lblRole = new Label("Rôle actif :");
        lblRole.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

        ComboBox<Role> cbRole = new ComboBox<>(FXCollections.observableArrayList(Role.values()));
        cbRole.setValue(Role.AGENT);
        SecurityContext.setUtilisateur(new Utilisateur("utilisateur_ui", Role.AGENT));
        cbRole.setOnAction(e -> {
            Role r = cbRole.getValue();
            SecurityContext.setUtilisateur(new Utilisateur("utilisateur_ui", r));
            logUI("Changement de rôle utilisateur -> " + r);
        });

        lblEtat = new Label("État : " + expeditionCourante.getEtat().getNomEtat());
        lblEtat.setStyle("-fx-text-fill: #38bdf8; -fx-font-weight: bold; -fx-font-size: 14px;");

        lblCoutTotal = new Label("Coût estimé : 0.00 DH");
        lblCoutTotal.setStyle("-fx-text-fill: #4ade80; -fx-font-weight: bold; -fx-font-size: 14px;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        topBar.getChildren().addAll(lblRole, cbRole, spacer, lblEtat, lblCoutTotal);
        root.setTop(topBar);

        VBox centerBox = new VBox(12);
        centerBox.setPadding(new Insets(12, 0, 12, 0));

        HBox colisBox = new HBox(10);
        TextField txtCodeExp = new TextField("EXP-2026-01");
        TextField txtRefColis = new TextField("COLIS-99");
        TextField txtPoids = new TextField("10.0");
        txtPoids.setPrefWidth(70);
        Button btnNouvelleExp = new Button("Nouvelle Expédition");
        btnNouvelleExp.setOnAction(e -> {
            try {
                double p = Double.parseDouble(txtPoids.getText());
                expeditionCourante = new Expedition(txtCodeExp.getText(), new Colis(txtRefColis.getText(), p));
                abonnerObservateursUI(expeditionCourante);
                rafraichirVue();
                logUI("Nouvelle expédition créée : " + expeditionCourante.getCode());
            } catch (Exception ex) {
                afficherErreur("Erreur création", ex.getMessage());
            }
        });
        colisBox.getChildren().addAll(new Label("Code Exp:"), txtCodeExp, new Label("Colis:"), txtRefColis, new Label("Poids (kg):"), txtPoids, btnNouvelleExp);

        GridPane gridTroncon = new GridPane();
        gridTroncon.setHgap(10);
        gridTroncon.setVgap(8);
        gridTroncon.setStyle("-fx-border-color: #cbd5e1; -fx-padding: 10; -fx-border-radius: 5;");

        ComboBox<String> cbDepart = new ComboBox<>(FXCollections.observableArrayList(sitesMap.keySet()));
        cbDepart.setValue("Casablanca");
        ComboBox<String> cbArrivee = new ComboBox<>(FXCollections.observableArrayList(sitesMap.keySet()));
        cbArrivee.setValue("Rabat");
        TextField txtDistance = new TextField("90");
        txtDistance.setPrefWidth(70);

        ComboBox<String> cbPolitique = new ComboBox<>(FXCollections.observableArrayList("STANDARD", "EXPRESS", "HERITE"));
        cbPolitique.setValue("STANDARD");

        CheckBox chkSuivi = new CheckBox("Suivi renforcé (+3 DH)");
        CheckBox chkManutention = new CheckBox("Manutention spéciale (+7 DH)");

        Button btnAjouterTroncon = new Button("Ajouter Tronçon");
        btnAjouterTroncon.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white;");
        btnAjouterTroncon.setOnAction(e -> {
            try {
                Site dep = sitesMap.get(cbDepart.getValue());
                Site arr = sitesMap.get(cbArrivee.getValue());
                double dist = Double.parseDouble(txtDistance.getText());
                PolitiqueTarifaire pol = PolitiqueTarifaireFactory.creerPolitique(cbPolitique.getValue());

                ITroncon troncon = new Troncon(dep, arr, dist, pol);
                if (chkSuivi.isSelected()) troncon = new SuiviRenforceDecorator(troncon);
                if (chkManutention.isSelected()) troncon = new ManutentionSpecialeDecorator(troncon);

                expeditionCourante.ajouterTroncon(troncon);
                rafraichirVue();
                logUI("Tronçon ajouté : " + troncon.getDescription());
            } catch (Exception ex) {
                afficherErreur("Erreur ajout tronçon", ex.getMessage());
            }
        });

        gridTroncon.addRow(0, new Label("Départ:"), cbDepart, new Label("Arrivée:"), cbArrivee, new Label("Distance (km):"), txtDistance);
        gridTroncon.addRow(1, new Label("Tarif:"), cbPolitique, chkSuivi, chkManutention, btnAjouterTroncon);

        ListView<String> listViewItineraire = new ListView<>(tronconsListItems);
        listViewItineraire.setPrefHeight(140);

        HBox actionBox = new HBox(12);
        Button btnExpedier = new Button("Expédier le colis");
        btnExpedier.setStyle("-fx-background-color: #d97706; -fx-text-fill: white; -fx-font-weight: bold;");
        btnExpedier.setOnAction(e -> {
            try {
                expeditionCourante.expedier();
                rafraichirVue();
            } catch (Exception ex) {
                afficherErreur("Transition refusée", ex.getMessage());
            }
        });

        Button btnLivrer = new Button("Confirmer la livraison");
        btnLivrer.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;");
        btnLivrer.setOnAction(e -> {
            try {
                expeditionCourante.confirmerLivraison();
                rafraichirVue();
            } catch (Exception ex) {
                afficherErreur("Transition refusée", ex.getMessage());
            }
        });

        Button btnVoirLogsAOP = new Button("Afficher Logs AOP");
        btnVoirLogsAOP.setOnAction(e -> {
            for (String log : LoggingAspect.getLogs()) consoleArea.appendText(log + "\n");
        });

        actionBox.getChildren().addAll(btnExpedier, btnLivrer, btnVoirLogsAOP);

        centerBox.getChildren().addAll(
                new Label("1. Paramètres de l'Expédition :"), colisBox,
                new Label("2. Ajouter un Tronçon à l'itinéraire :"), gridTroncon,
                new Label("3. Itinéraire ordonné :"), listViewItineraire,
                actionBox
        );
        root.setCenter(centerBox);

        VBox bottomBox = new VBox(5);
        consoleArea.setEditable(false);
        consoleArea.setPrefHeight(130);
        bottomBox.getChildren().addAll(new Label("Notifications Observateurs & Journalisation AOP :"), consoleArea);
        root.setBottom(bottomBox);

        rafraichirVue();
        primaryStage.setTitle("GLSID ENSET - Gestion des Expéditions");
        primaryStage.setScene(new Scene(root, 860, 650));
        primaryStage.show();
    }

    private void initSites() {
        sitesMap.put("Casablanca", new Site("CASA-01", "Casablanca", TypeSite.DEPOT));
        sitesMap.put("Rabat", new Site("RBT-01", "Rabat", TypeSite.CENTRE_DE_TRI));
        sitesMap.put("Kénitra", new Site("KEN-01", "Kénitra", TypeSite.POINT_RELAIS));
        sitesMap.put("Tanger", new Site("TNG-01", "Tanger", TypeSite.DEPOT));
    }

    private void initExpeditionParDefaut() {
        expeditionCourante = new Expedition("EXP-2026-01", new Colis("COLIS-99", 10.0));
        abonnerObservateursUI(expeditionCourante);
    }

    private void abonnerObservateursUI(Expedition exp) {
        exp.abonner((e, ancien, nouveau) -> logUI("[OBSERVER - TABLEAU DE BORD] " + e.getCode() + " : " + ancien + " -> " + nouveau));
        exp.abonner((e, ancien, nouveau) -> logUI("[OBSERVER - SERVICE CLIENT] Colis " + e.getColis().getReference() + " est maintenant : " + nouveau));
    }

    private void rafraichirVue() {
        tronconsListItems.clear();
        double poids = expeditionCourante.getColis().getPoidsKg();
        for (ITroncon t : expeditionCourante.getItineraire()) {
            tronconsListItems.add(t.getDescription() + String.format(" | Coût: %.2f DH", t.calculerCout(poids)));
        }
        lblEtat.setText("État : " + expeditionCourante.getEtat().getNomEtat());
        if (expeditionCourante.estItineraireValide()) {
            lblCoutTotal.setText(String.format("Coût estimé : %.2f DH", expeditionCourante.estimerCout()));
        } else {
            lblCoutTotal.setText("Coût estimé : Itinéraire incomplet");
        }
    }

    private void logUI(String message) { consoleArea.appendText(message + "\n"); }

    private void afficherErreur(String titre, String message) {
        logUI("[ERREUR] " + titre + " : " + message);
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) { launch(args); }
}