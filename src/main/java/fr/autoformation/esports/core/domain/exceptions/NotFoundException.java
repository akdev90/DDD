package fr.autoformation.esports.core.domain.exceptions;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String entity, String key) {
        super(
                String.format("Entity %s with key %s not found",
                        entity ,
                        key)
        );
    }
}
