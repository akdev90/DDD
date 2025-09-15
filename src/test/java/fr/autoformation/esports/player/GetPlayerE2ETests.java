package fr.autoformation.esports.player;

import fr.autoformation.esports.PostgreSQLTestConfiguration;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.domain.model.Player;
import fr.autoformation.esports.player.domain.viewmodel.PlayerViewModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@Import(PostgreSQLTestConfiguration.class)
@Transactional
public class GetPlayerE2ETests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PlayerRepository playerRepository;

    @Test
    public void shouldGetPlayer() throws Exception{

        var player = new Player("id", "name");
        playerRepository.save(player);

        var result = mockMvc
                .perform(MockMvcRequestBuilders.get("/players/" + player.getId()))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        var playerViewModel = objectMapper.readValue(
                result.getResponse().getContentAsString(),
                PlayerViewModel.class
        );

        Assertions.assertNotNull(playerViewModel);
        Assertions.assertEquals(player.getName(), playerViewModel.getName());
    }


    @Test
    public void whenGetPlayerDoesNotExist_shouldFail() throws Exception{

        var player = new Player("id", "name");

        mockMvc
                .perform(MockMvcRequestBuilders.get("/players/" + player.getId()))
                .andExpect(MockMvcResultMatchers.status().isNotFound());

    }
}
