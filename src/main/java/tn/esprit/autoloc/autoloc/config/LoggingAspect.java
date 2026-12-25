
package tn.esprit.autoloc.autoloc.config;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* tn.esprit.autoloc.autoloc.service..*(..))")
    public void logBefore(JoinPoint joinPoint) {

        log.info(">>> DEBUT : {} | Parametres : {}",
                joinPoint.getSignature().toShortString(),
                Arrays.deepToString(joinPoint.getArgs()));
    }

    @After("execution(* tn.esprit.autoloc.autoloc.service..*(..))")
    public void logAfter(JoinPoint joinPoint) {

        log.info("<<< FIN : {}",
                joinPoint.getSignature().toShortString());
    }

    @AfterReturning(
            pointcut = "execution(* tn.esprit.autoloc.autoloc.service..*(..))",
            returning = "result"
    )
    public void logAfterReturning(
            JoinPoint joinPoint, Object result) {

        String typeRetour = result == null
                ? "void/null"
                : result.getClass().getSimpleName();

        log.info("*** SUCCES : {} | Type de retour : {}",
                joinPoint.getSignature().toShortString(),
                typeRetour);
    }
}
