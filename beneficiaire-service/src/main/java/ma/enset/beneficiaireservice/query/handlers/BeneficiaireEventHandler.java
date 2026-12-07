package ma.enset.beneficiaireservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import ma.enset.beneficiaireservice.events.BeneficiaireCreeEvent;
import ma.enset.beneficiaireservice.query.entities.Beneficiaire;
import ma.enset.beneficiaireservice.query.repository.BeneficiaireRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BeneficiaireEventHandler {
    private final BeneficiaireRepository beneficiaireRepository;

    public BeneficiaireEventHandler(BeneficiaireRepository beneficiaireRepository) {
        this.beneficiaireRepository = beneficiaireRepository;
    }

    @EventHandler
    public void on(BeneficiaireCreeEvent event) {
        log.info("Query side BeneficiaireCreeEvent received");
        Beneficiaire beneficiaire = Beneficiaire.builder()
                .id(event.beneficiaireId())
                .nom(event.nom())
                .prenom(event.prenom())
                .rib(event.rib())
                .type(event.type())
                .build();
        beneficiaireRepository.save(beneficiaire);
    }
}
