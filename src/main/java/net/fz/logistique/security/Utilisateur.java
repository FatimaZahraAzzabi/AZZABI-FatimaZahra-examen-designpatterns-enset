package net.fz.logistique.security;

public class Utilisateur {
    private final String username;
    private final Role role;

    public Utilisateur(String username, Role role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() { return username; }
    public Role getRole() { return role; }
    @Override public String toString() { return username + " [" + role + "]"; }
}
