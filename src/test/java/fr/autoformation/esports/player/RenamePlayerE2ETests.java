package fr.autoformation.esports.player;

import fr.autoformation.esports.PostgreSQLTestConfiguration;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.domain.model.Player;
import fr.autoformation.esports.player.infrastructure.spring.RenamePlayerDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@Import(PostgreSQLTestConfiguration.class)
@Transactional
public class RenamePlayerE2ETests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PlayerRepository playerRepository;

    @Test
    public void shouldRenamePlayer() throws Exception{

        var existingPlayer = new Player("123","player");
        playerRepository.save(existingPlayer);

        var renameDto = new RenamePlayerDto("new name");

        mockMvc
                .perform(MockMvcRequestBuilders.patch(
                        "/players/" + existingPlayer.getId() + "/name"
                        )
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(renameDto)))
                .andExpect(MockMvcResultMatchers.status().isOk());

       var player = playerRepository.findById(existingPlayer.getId()).get();

        Assertions.assertNotNull(player);
        Assertions.assertEquals(renameDto.getName(), player.getName());
    }

    @Test
    public void whenRenamePlayerDoesNotExist_shouldFail() throws Exception{

        var notExistingPlayerId = "456";

        var renameDto = new RenamePlayerDto("new name");

        mockMvc
                .perform(MockMvcRequestBuilders.patch(
                        "/players/" + notExistingPlayerId + "/name"
                        )
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(renameDto)))
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andReturn();
    }
}
