package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        String methode = joinPoint.getSignature().getName();
        long debut = System.currentTimeMillis();
        try {
            // Execution de la vraie methode ; on retourne son resultat
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            log.info("[PERFORMANCE] Methode {} executee en {} ms", methode, duree);
            if (duree > SEUIL_MS) {
                log.warn("[PERFORMANCE] ATTENTION : la methode {} est lente ({} ms > {} ms)", methode, duree, SEUIL_MS);
            }
        }
    }
}
