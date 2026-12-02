package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    // Avant chaque methode de la couche service : nom + valeurs des parametres
    @Before("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logAvant(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getName();
        Object[] parametres = joinPoint.getArgs();
        log.info("[LOG-AVANT] Methode appelee : {} | Parametres : {}", methode, Arrays.toString(parametres));
    }

    // Apres chaque methode de la couche service : nom de la methode terminee
    @After("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logApres(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getName();
        log.info("[LOG-APRES] Fin d'execution de la methode : {}", methode);
    }
}
