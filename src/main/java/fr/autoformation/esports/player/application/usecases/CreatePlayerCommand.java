package fr.autoformation.esports.player.application.usecases;

import an.awesome.pipelinr.Command;
import fr.autoformation.esports.player.domain.viewmodel.IdResponse;

public class CreatePlayerCommand implements Command<IdResponse> {

    private String name;

    public CreatePlayerCommand(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
