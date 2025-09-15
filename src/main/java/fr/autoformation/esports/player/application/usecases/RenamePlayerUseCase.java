package fr.autoformation.esports.player.application.usecases;

import an.awesome.pipelinr.Command;
import fr.autoformation.esports.core.domain.exceptions.NotFoundException;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.domain.model.Player;

public class RenamePlayerUseCase implements Command.Handler<RenamePlayerCommand, Void> {

    private PlayerRepository playerRepository;

    public RenamePlayerUseCase(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public Void handle(RenamePlayerCommand command) {
        var playerQuery = playerRepository.findById(command.getId());
        if(playerQuery.isEmpty()) {
            throw new NotFoundException("Player", command.getId());
        }
        Player player = playerQuery.get();
        player.rename(command.getName());
        playerRepository.save(player);
        return null;
    }
}
