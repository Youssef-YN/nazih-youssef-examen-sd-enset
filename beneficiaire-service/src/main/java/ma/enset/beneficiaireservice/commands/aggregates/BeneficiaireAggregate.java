package ma.enset.beneficiaireservice.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import ma.enset.beneficiaireservice.commands.commands.CreerBeneficiaireCommand;
import ma.enset.beneficiaireservice.enums.TypePersonne;
import ma.enset.beneficiaireservice.events.BeneficiaireCreeEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class BeneficiaireAggregate {
    @AggregateIdentifier
    private String beneficiaireId;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne type;

    public BeneficiaireAggregate() {
    }

    @CommandHandler
    public BeneficiaireAggregate(CreerBeneficiaireCommand command) {
        log.info("CreerBeneficiaireCommand received");
        if (command.nom() == null || command.nom().isBlank())
            throw new IllegalArgumentException("Le nom est obligatoire");
        if (command.type() == null)
            throw new IllegalArgumentException("Le type de personne est obligatoire");
        if (!verifierRib(command.rib()))
            throw new IllegalArgumentException("RIB invalide");
        AggregateLifecycle.apply(new BeneficiaireCreeEvent(
                command.id(),
                command.nom(),
                command.prenom(),
                command.rib(),
                command.type()));
    }

    @EventSourcingHandler
    public void on(BeneficiaireCreeEvent event) {
        log.info("BeneficiaireCreeEvent occurred");
        this.beneficiaireId = event.beneficiaireId();
        this.nom = event.nom();
        this.prenom = event.prenom();
        this.rib = event.rib();
        this.type = event.type();
    }

    private boolean verifierRib(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }
}
