package tn.sesame.saveat.utils;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.util.Set;
import java.util.stream.Collectors;

public class ValidationUtils {

    private static final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
    private static final Validator validator = factory.getValidator();

    // Valider un DTO et retourner les messages d’erreurs
    public static <T> Set<String> validate(T object) {
        Set<ConstraintViolation<T>> violations = validator.validate(object);

        return violations.stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.toSet());
    }

    // Vérifier si le DTO est valide
    public static <T> boolean isValid(T object) {
        return validator.validate(object).isEmpty();
    }

    // Lancer une exception si le DTO est invalide
    public static <T> void validateOrThrow(T object) {
        Set<String> errors = validate(object);
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(
                    "Validation error(s): " + String.join(", ", errors)
            );
        }
    }
}
