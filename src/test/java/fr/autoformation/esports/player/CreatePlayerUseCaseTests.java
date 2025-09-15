package fr.autoformation.esports.player;

import fr.autoformation.esports.player.application.usecases.CreatePlayerCommand;
import fr.autoformation.esports.player.application.usecases.CreatePlayerUseCase;
import fr.autoformation.esports.player.domain.model.Player;
import fr.autoformation.esports.player.domain.viewmodel.IdResponse;
import fr.autoformation.esports.player.infrastructure.persistance.ram.InMemoryPlayerRepository;
import org.junit.Assert;
import org.junit.jupiter.api.Test;

public class CreatePlayerUseCaseTests {

    @Test
    void shouldCreatePlayer() {
        var repository = new InMemoryPlayerRepository();
        var useCase = new CreatePlayerUseCase(repository);

        IdResponse idPlayer = useCase.handle(new CreatePlayerCommand("nom"));
        var expectedPlayer = new Player(idPlayer.getId(), "nom");

        Player actualPlayer = repository.findById(expectedPlayer.getId()).get();

        Assert.assertEquals(expectedPlayer.getName(), actualPlayer.getName());
    }
}
