package ma.enset.virementservice;

import lombok.extern.slf4j.Slf4j;
import ma.enset.virementservice.commands.commands.CreerVirementCommand;
import ma.enset.virementservice.commands.commands.ModifierEtatVirementCommand;
import ma.enset.virementservice.enums.EtatVirement;
import ma.enset.virementservice.enums.TypeVirement;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@Slf4j
public class VirementServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(VirementServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CommandGateway commandGateway) {
        return args -> {
            try {
                String ribSource = "999988887777666655554444";
                commandGateway.sendAndWait(new CreerVirementCommand("V1", "B1", ribSource, 1500, "Loyer", TypeVirement.NORMAL));
                commandGateway.sendAndWait(new CreerVirementCommand("V2", "B2", ribSource, 300, "Cadeau", TypeVirement.INSTANTANE));
                commandGateway.sendAndWait(new CreerVirementCommand("V3", "B3", ribSource, 5000, "Facture", TypeVirement.NORMAL));
                commandGateway.sendAndWait(new ModifierEtatVirementCommand("V1", EtatVirement.EXECUTED));
                commandGateway.sendAndWait(new ModifierEtatVirementCommand("V3", EtatVirement.REJECTED));
            } catch (Exception e) {
                log.info("Donnees de test deja presentes");
            }
        };
    }
}
