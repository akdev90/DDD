package fr.autoformation.esports.player.infrastructure.spring;

import an.awesome.pipelinr.Pipeline;
import fr.autoformation.esports.player.application.usecases.CreatePlayerCommand;
import fr.autoformation.esports.player.application.usecases.DeletePlayerCommand;
import fr.autoformation.esports.player.application.usecases.GetPlayerCommand;
import fr.autoformation.esports.player.application.usecases.RenamePlayerCommand;
import fr.autoformation.esports.player.domain.viewmodel.IdResponse;
import fr.autoformation.esports.player.domain.viewmodel.PlayerViewModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/players")
@Transactional
public class PlayerController {

    private final Pipeline pipeline;

    public PlayerController(Pipeline pipeline) {
        this.pipeline = pipeline;
    }

    @PostMapping
    public ResponseEntity<IdResponse> createPlayer(@RequestBody CreatePlayerDto createPlayerDto) {
        var result = pipeline.send(new CreatePlayerCommand(createPlayerDto.getName()));
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}/name")
    public ResponseEntity<Void> renamePlayerName(
            @RequestBody RenamePlayerDto renamePlayerDto,
            @PathVariable("id") String id
    ){
       pipeline.send(new RenamePlayerCommand(id, renamePlayerDto.getName()));
       return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}/id")
    public ResponseEntity<Void> deletePlayer(
            @PathVariable("id") String id
    ){
       pipeline.send(new DeletePlayerCommand(id));
       return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerViewModel> readPlayer(
            @PathVariable("id") String id
    ){
        var playerViewModel = pipeline.send(new GetPlayerCommand(id));
        return new ResponseEntity<>(playerViewModel, HttpStatus.OK);
    }
}
