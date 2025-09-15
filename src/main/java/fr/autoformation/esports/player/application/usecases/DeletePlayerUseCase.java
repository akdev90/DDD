package fr.autoformation.esports.player.application.usecases;

import an.awesome.pipelinr.Command;
import fr.autoformation.esports.core.domain.exceptions.NotFoundException;
import fr.autoformation.esports.player.application.ports.PlayerRepository;

public class DeletePlayerUseCase implements Command.Handler<DeletePlayerCommand, Void> {

    private PlayerRepository playerRepository;

    public DeletePlayerUseCase(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public Void handle(DeletePlayerCommand command) {
        var playerQuery = playerRepository.findById(command.getId())
                .orElseThrow(()->
             new NotFoundException("Player", command.getId()));

        playerRepository.delete(playerQuery);
        return null;
    }
}
