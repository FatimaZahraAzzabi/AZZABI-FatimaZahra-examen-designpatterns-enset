package net.fz.logistique.security;

public class SecurityContext {
    private static final ThreadLocal<Utilisateur> currentUser = new ThreadLocal<>();
    public static void setUtilisateur(Utilisateur utilisateur) { currentUser.set(utilisateur); }
    public static Utilisateur getUtilisateur() { return currentUser.get(); }
    public static void clear() { currentUser.remove(); }
}
