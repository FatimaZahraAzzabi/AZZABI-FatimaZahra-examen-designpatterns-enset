package net.fz.logistique.aspects;

import net.fz.logistique.security.*;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class SecurityAspect {
    @Before("execution(* net.fz.logistique.model.Expedition.expedier(..)) || " +
            "execution(* net.fz.logistique.model.Expedition.confirmerLivraison(..))")
    public void verifierRoleAgent(JoinPoint joinPoint) {
        Utilisateur user = SecurityContext.getUtilisateur();
        String methode = joinPoint.getSignature().getName();
        if (user == null || user.getRole() != Role.AGENT) {
            throw new AccesRefuseException("Accès refusé à " + methode + "() : rôle AGENT requis.");
        }
    }
}
