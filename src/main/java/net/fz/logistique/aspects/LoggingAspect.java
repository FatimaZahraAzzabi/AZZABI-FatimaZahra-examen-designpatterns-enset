package net.fz.logistique.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Aspect
public class LoggingAspect {
    private static final List<String> logs = Collections.synchronizedList(new ArrayList<>());
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    @Around("execution(* net.fz.logistique.model..*(..)) || " +
            "execution(* net.fz.logistique.strategy..*(..)) || " +
            "execution(* net.fz.logistique.decorator..*(..)) || " +
            "execution(* net.fz.logistique.state..*(..))")
    public Object journaliserAppel(ProceedingJoinPoint joinPoint) throws Throwable {
        String signature = joinPoint.getSignature().toShortString();
        String timestamp = LocalDateTime.now().format(FORMATTER);
        try {
            Object result = joinPoint.proceed();
            String entry = "[" + timestamp + "] [LOG] Méthode : " + signature + " -> Issue : SUCCÈS";
            logs.add(entry);
            System.out.println(entry);
            return result;
        } catch (Throwable ex) {
            String entry = "[" + timestamp + "] [LOG] Méthode : " + signature + " -> Issue : EXCEPTION (" + ex.getClass().getSimpleName() + ": " + ex.getMessage() + ")";
            logs.add(entry);
            System.err.println(entry);
            throw ex;
        }
    }

    public static List<String> getLogs() { return new ArrayList<>(logs); }
    public static void clearLogs() { logs.clear(); }
}
