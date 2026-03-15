package sc.senai.mapaempreendedor.service.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Anotação de validação para garantir que o município
 * informado pertence ao estado de Santa Catarina.
 *
 * @author Edenilson Alves Gonçalves
 */
@Documented
@Constraint(validatedBy = MunicipioSantaCatarinaValidator.class)
@Target({FIELD, PARAMETER, ANNOTATION_TYPE})
@Retention(RUNTIME)
public @interface MunicipioSantaCatarina {

    /**
     * Define a mensagem padrão para município inválido.
     *
     * @return mensagem de erro de validação
     */
    String message() default "Município inválido: informe um município válido de Santa Catarina";

    /**
     * Define grupos de validação.
     *
     * @return grupos de validação
     */
    Class<?>[] groups() default {};

    /**
     * Define payloads de validação.
     *
     * @return payloads de validação
     */
    Class<? extends Payload>[] payload() default {};
}
