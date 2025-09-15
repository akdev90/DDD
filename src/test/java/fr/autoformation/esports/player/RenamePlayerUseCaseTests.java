package fr.autoformation.esports.player;

import fr.autoformation.esports.core.domain.exceptions.NotFoundException;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.application.usecases.RenamePlayerCommand;
import fr.autoformation.esports.player.application.usecases.RenamePlayerUseCase;
import fr.autoformation.esports.player.domain.model.Player;
import fr.autoformation.esports.player.infrastructure.persistance.ram.InMemoryPlayerRepository;
import org.junit.Assert;
import org.junit.jupiter.api.Test;

public class RenamePlayerUseCaseTests {

    private final PlayerRepository repository = new InMemoryPlayerRepository();

    private RenamePlayerUseCase createHandler() {
       return new RenamePlayerUseCase(repository);
    }

    @Test
    void shouldRenamePlayer() {
        var actualPlayer = new Player("123", "name");
        repository.save(actualPlayer);

        var useCase = createHandler();

        RenamePlayerCommand command = new RenamePlayerCommand(actualPlayer.getId(), "new nom");
        useCase.handle(command);

        Player renamedPlayer = repository.findById(actualPlayer.getId()).get();

        Assert.assertEquals(command.getName(), renamedPlayer.getName());
    }

    @Test
    void whenPlayerDoesNotExist_shouldThrowNotFound() {
          var playerNotExistId = "123";

        var useCase = createHandler();

        RenamePlayerCommand command = new RenamePlayerCommand(playerNotExistId, "new nom");
        NotFoundException notFoundException = Assert.assertThrows(NotFoundException.class,
                () -> useCase.handle(command));
        Assert.assertEquals("Entity Player with key 123 not found", notFoundException.getMessage());
    }
}
