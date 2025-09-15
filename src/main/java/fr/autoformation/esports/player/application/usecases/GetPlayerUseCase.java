package fr.autoformation.esports.player.application.usecases;

import an.awesome.pipelinr.Command;
import fr.autoformation.esports.core.domain.exceptions.NotFoundException;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.domain.viewmodel.PlayerViewModel;

public class GetPlayerUseCase implements Command.Handler<GetPlayerCommand, PlayerViewModel> {

    private PlayerRepository playerRepository;

    public GetPlayerUseCase(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public PlayerViewModel handle(GetPlayerCommand command) {
        var player = playerRepository.findById(command.getId())
                .orElseThrow(()->
             new NotFoundException("Player", command.getId()));

        return new PlayerViewModel(player.getId(), player.getName());
    }
}
