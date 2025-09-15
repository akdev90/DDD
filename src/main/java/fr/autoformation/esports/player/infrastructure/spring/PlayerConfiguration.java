package fr.autoformation.esports.player.infrastructure.spring;

import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.application.usecases.DeletePlayerUseCase;
import fr.autoformation.esports.player.application.usecases.GetPlayerUseCase;
import fr.autoformation.esports.player.application.usecases.RenamePlayerUseCase;
import fr.autoformation.esports.player.infrastructure.persistance.jpa.SQLPlayerRepository;
import fr.autoformation.esports.player.application.usecases.CreatePlayerUseCase;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PlayerConfiguration {

    @Bean
    PlayerRepository playerRepository(EntityManager entityManager) {
         return new SQLPlayerRepository(entityManager);
    }

    @Bean
    CreatePlayerUseCase createPlayerUseCase(PlayerRepository playerRepository) {
        return new CreatePlayerUseCase(playerRepository);
    }

    @Bean
    RenamePlayerUseCase renamePlayerUseCase(PlayerRepository playerRepository) {
        return new RenamePlayerUseCase(playerRepository);
    }

    @Bean
    DeletePlayerUseCase deletePlayerUseCase(PlayerRepository playerRepository) {
        return new DeletePlayerUseCase(playerRepository);
    }

    @Bean
    GetPlayerUseCase getPlayerUseCase(PlayerRepository playerRepository) {
        return new GetPlayerUseCase(playerRepository);
    }
}
