package ma.enset.virementservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import ma.enset.virementservice.events.EtatVirementModifieEvent;
import ma.enset.virementservice.events.VirementCreeEvent;
import ma.enset.virementservice.query.entities.Virement;
import ma.enset.virementservice.query.repository.VirementRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class VirementEventHandler {
    private final VirementRepository virementRepository;

    public VirementEventHandler(VirementRepository virementRepository) {
        this.virementRepository = virementRepository;
    }

    @EventHandler
    public void on(VirementCreeEvent event, EventMessage<VirementCreeEvent> eventMessage) {
        log.info("Query side VirementCreeEvent received");
        Virement virement = Virement.builder()
                .id(event.virementId())
                .beneficiaireId(event.beneficiaireId())
                .ribSource(event.ribSource())
                .montant(event.montant())
                .description(event.description())
                .date(eventMessage.getTimestamp())
                .type(event.type())
                .etat(event.etat())
                .build();
        virementRepository.save(virement);
    }

    @EventHandler
    public void on(EtatVirementModifieEvent event) {
        log.info("Query side EtatVirementModifieEvent received");
        Virement virement = virementRepository.findById(event.virementId()).get();
        virement.setEtat(event.etat());
        virementRepository.save(virement);
    }
}
