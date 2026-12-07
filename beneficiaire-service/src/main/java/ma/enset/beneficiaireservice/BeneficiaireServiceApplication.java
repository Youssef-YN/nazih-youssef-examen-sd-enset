package ma.enset.beneficiaireservice;

import lombok.extern.slf4j.Slf4j;
import ma.enset.beneficiaireservice.commands.commands.CreerBeneficiaireCommand;
import ma.enset.beneficiaireservice.enums.TypePersonne;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@Slf4j
public class BeneficiaireServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeneficiaireServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CommandGateway commandGateway) {
        return args -> {
            try {
                commandGateway.sendAndWait(new CreerBeneficiaireCommand("B1", "Alaoui", "Hassan", "123456789012345678901234", TypePersonne.PHYSIQUE));
                commandGateway.sendAndWait(new CreerBeneficiaireCommand("B2", "Bennani", "Imane", "234567890123456789012345", TypePersonne.PHYSIQUE));
                commandGateway.sendAndWait(new CreerBeneficiaireCommand("B3", "Atlas", "Sarl", "345678901234567890123456", TypePersonne.MORALE));
            } catch (Exception e) {
                log.info("Donnees de test deja presentes");
            }
        };
    }
}
