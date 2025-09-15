package fr.autoformation.esports.player.application.usecases;

import an.awesome.pipelinr.Command;
import fr.autoformation.esports.player.domain.viewmodel.PlayerViewModel;

public class GetPlayerCommand implements Command<PlayerViewModel> {

    private final String id;

    public GetPlayerCommand(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
