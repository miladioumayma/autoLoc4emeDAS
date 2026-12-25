
package tn.esprit.autoloc.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger log =
            LoggerFactory.getLogger(PerformanceAspect.class);

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.autoloc.autoloc.service..*(..))")
    public Object mesurerTempsExecution(
            ProceedingJoinPoint joinPoint) throws Throwable {

        long debut = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {

            long dureeMs =
                    (System.nanoTime() - debut) / 1_000_000;

            String methode =
                    joinPoint.getSignature().toShortString();

            log.info("TEMPS EXECUTION : {} = {} ms",
                    methode, dureeMs);

            if (dureeMs > SEUIL_MS) {
                log.warn(
                        "PERFORMANCE LENTE : {} a dépassé {} ms ({} ms)",
                        methode, SEUIL_MS, dureeMs
                );
            }
        }
    }
}
