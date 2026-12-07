package net.fz.logistique.model;

public enum TypeSite {
    DEPOT("Dépôt"),
    CENTRE_DE_TRI("Centre de tri"),
    POINT_RELAIS("Point relais");

    private final String libelle;

    TypeSite(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
