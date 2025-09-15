package fr.autoformation.esports.player.infrastructure.persistance.ram;

import fr.autoformation.esports.core.infrastructure.persistance.ram.InMemoryBaseRepository;
import fr.autoformation.esports.player.application.ports.PlayerRepository;
import fr.autoformation.esports.player.domain.model.Player;

public class InMemoryPlayerRepository extends InMemoryBaseRepository<Player> implements PlayerRepository {
}
