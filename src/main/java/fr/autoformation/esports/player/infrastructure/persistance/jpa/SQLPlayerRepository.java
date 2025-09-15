package fr.autoformation.esports.player.infrastructure.persistance.jpa;

import fr.autoformation.esports.core.infrastructure.persistance.sql.SQLBaseRepository;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.domain.model.Player;
import jakarta.persistence.EntityManager;


public class SQLPlayerRepository extends SQLBaseRepository<Player> implements PlayerRepository {

    public SQLPlayerRepository(EntityManager entityManager) {
        super(entityManager);
    }

    @Override
    public Class<Player> getEntityClass() {
        return Player.class;
    }
}
