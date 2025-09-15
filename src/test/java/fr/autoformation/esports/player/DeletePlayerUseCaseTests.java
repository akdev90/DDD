package fr.autoformation.esports.player;

import fr.autoformation.esports.core.domain.exceptions.NotFoundException;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.application.usecases.DeletePlayerCommand;
import fr.autoformation.esports.player.application.usecases.DeletePlayerUseCase;
import fr.autoformation.esports.player.domain.model.Player;
import fr.autoformation.esports.player.infrastructure.persistance.ram.InMemoryPlayerRepository;
import org.junit.Assert;
import org.junit.jupiter.api.Test;

import java.util.Optional;

public class DeletePlayerUseCaseTests {

    private final PlayerRepository repository = new InMemoryPlayerRepository();

    private DeletePlayerUseCase createHandler() {
       return new DeletePlayerUseCase(repository);
    }

    @Test
    void shouldDeletePlayer() {
        var actualPlayer = new Player("123", "name");
        repository.save(actualPlayer);

        var useCase = createHandler();

        DeletePlayerCommand command = new DeletePlayerCommand(actualPlayer.getId());
        useCase.handle(command);

        Optional<Player> playerQuery = repository.findById(actualPlayer.getId());

        Assert.assertTrue(playerQuery.isEmpty());
    }

    @Test
    void whenPlayerDoesNotExist_shouldThrowNotFound() {
          var playerNotExistId = "123";

        var useCase = createHandler();

        DeletePlayerCommand command = new DeletePlayerCommand(playerNotExistId);

        NotFoundException notFoundException = Assert.assertThrows(NotFoundException.class,
                () -> useCase.handle(command));

        Assert.assertEquals("Entity Player with key 123 not found", notFoundException.getMessage());
    }
}
