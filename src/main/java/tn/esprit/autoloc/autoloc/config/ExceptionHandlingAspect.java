
package tn.esprit.autoloc.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger log =
            LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(
            pointcut = "execution(* tn.esprit.autoloc.autoloc.service..*(..))",
            throwing = "exception"
    )
    public void gererException(
            JoinPoint joinPoint, Throwable exception) {

        log.error(
                "ERREUR dans la méthode {} : {}",
                joinPoint.getSignature().toShortString(),
                exception.getMessage(),
                exception
        );
    }
}
