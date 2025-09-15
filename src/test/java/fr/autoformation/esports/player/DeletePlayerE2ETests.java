package fr.autoformation.esports.player;

import fr.autoformation.esports.PostgreSQLTestConfiguration;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.domain.model.Player;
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
public class DeletePlayerE2ETests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PlayerRepository playerRepository;

    @Test
    public void shouldDeletePlayer() throws Exception{

        var existingPlayer = new Player("123","player");
        playerRepository.save(existingPlayer);

        mockMvc
                .perform(MockMvcRequestBuilders.delete(
                        "/players/" + existingPlayer.getId() + "/id"
                        )
                        .contentType(MediaType.APPLICATION_JSON)
                        )
                .andExpect(MockMvcResultMatchers.status().isOk());

       var playerQuery = playerRepository.findById(existingPlayer.getId());

        Assertions.assertTrue(playerQuery.isEmpty());
    }

    @Test
    public void whenDeletePlayerDoesNotExist_shouldFail() throws Exception{

        var notExistingPlayerId = "456";

        mockMvc
                .perform(MockMvcRequestBuilders.delete(
                        "/players/" + notExistingPlayerId + "/id"
                        )
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andReturn();
    }
}
