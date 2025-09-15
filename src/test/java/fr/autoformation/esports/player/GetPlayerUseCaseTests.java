package fr.autoformation.esports.player;

import fr.autoformation.esports.core.domain.exceptions.NotFoundException;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.application.usecases.GetPlayerCommand;
import fr.autoformation.esports.player.application.usecases.GetPlayerUseCase;
import fr.autoformation.esports.player.domain.model.Player;
import fr.autoformation.esports.player.domain.viewmodel.PlayerViewModel;
import fr.autoformation.esports.player.infrastructure.persistance.ram.InMemoryPlayerRepository;
import org.junit.Assert;
import org.junit.jupiter.api.Test;

public class GetPlayerUseCaseTests {

    private final PlayerRepository repository = new InMemoryPlayerRepository();

    private GetPlayerUseCase createHandler() {
       return new GetPlayerUseCase(repository);
    }

    @Test
    void shouldGetPlayer() {
        var actualPlayer = new Player("123", "name");
        repository.save(actualPlayer);

        var useCase = createHandler();

        GetPlayerCommand command = new GetPlayerCommand(actualPlayer.getId());
        PlayerViewModel playerViewModel = useCase.handle(command);

        Assert.assertNotNull(playerViewModel);
        Assert.assertEquals(playerViewModel.getId(), playerViewModel.getId());
        Assert.assertEquals(playerViewModel.getName(), playerViewModel.getName());
    }

    @Test
    void whenPlayerDoesNotExist_shouldThrowNotFound() {
          var playerNotExistId = "123";

        var useCase = createHandler();

        GetPlayerCommand command = new GetPlayerCommand(playerNotExistId);

        NotFoundException notFoundException = Assert.assertThrows(NotFoundException.class,
                () -> useCase.handle(command));

        Assert.assertEquals("Entity Player with key 123 not found", notFoundException.getMessage());
    }
}
