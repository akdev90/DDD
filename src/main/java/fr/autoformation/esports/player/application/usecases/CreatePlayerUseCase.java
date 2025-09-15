package fr.autoformation.esports.player.application.usecases;

import an.awesome.pipelinr.Command;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.domain.viewmodel.IdResponse;
import fr.autoformation.esports.player.domain.model.Player;

import java.util.UUID;

public class CreatePlayerUseCase implements Command.Handler<CreatePlayerCommand, IdResponse> {

    private PlayerRepository playerRepository;

    public CreatePlayerUseCase(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public IdResponse handle(CreatePlayerCommand command) {
        var player = new Player(UUID.randomUUID().toString(), command.getName());
         playerRepository.save(player);
         return new IdResponse(player.getId());
    }
}
