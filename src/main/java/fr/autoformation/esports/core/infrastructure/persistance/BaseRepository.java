package fr.autoformation.esports.core.infrastructure.persistance;

import fr.autoformation.esports.core.domain.model.BaseEntity;

import java.util.Optional;

public interface BaseRepository <T extends BaseEntity>{
    Optional<T> findById(String id);
    void save(T entity);
    void delete(T entity);
}
