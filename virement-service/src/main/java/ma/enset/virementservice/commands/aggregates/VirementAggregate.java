package ma.enset.virementservice.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import ma.enset.virementservice.commands.commands.CreerVirementCommand;
import ma.enset.virementservice.commands.commands.ModifierEtatVirementCommand;
import ma.enset.virementservice.enums.EtatVirement;
import ma.enset.virementservice.events.EtatVirementModifieEvent;
import ma.enset.virementservice.events.VirementCreeEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class VirementAggregate {
    @AggregateIdentifier
    private String virementId;
    private EtatVirement etat;

    public VirementAggregate() {
    }

    @CommandHandler
    public VirementAggregate(CreerVirementCommand command) {
        log.info("CreerVirementCommand received");
        if (command.beneficiaireId() == null || command.beneficiaireId().isBlank())
            throw new IllegalArgumentException("Le beneficiaire est obligatoire");
        if (command.type() == null)
            throw new IllegalArgumentException("Le type de virement est obligatoire");
        if (command.montant() <= 100)
            throw new IllegalArgumentException("Le montant doit etre strictement superieur a 100 DH");
        if (!verifierSolde(command.ribSource(), command.montant()))
            throw new RuntimeException("Solde insuffisant");
        AggregateLifecycle.apply(new VirementCreeEvent(
                command.id(),
                command.beneficiaireId(),
                command.ribSource(),
                command.montant(),
                command.description(),
                command.type(),
                EtatVirement.PENDING));
    }

    @EventSourcingHandler
    public void on(VirementCreeEvent event) {
        log.info("VirementCreeEvent occurred");
        this.virementId = event.virementId();
        this.etat = event.etat();
    }

    @CommandHandler
    public void handle(ModifierEtatVirementCommand command) {
        log.info("ModifierEtatVirementCommand received");
        if (!transitionAutorisee(this.etat, command.etat()))
            throw new RuntimeException("Transition " + this.etat + " -> " + command.etat() + " non autorisee");
        AggregateLifecycle.apply(new EtatVirementModifieEvent(command.id(), command.etat()));
    }

    @EventSourcingHandler
    public void on(EtatVirementModifieEvent event) {
        log.info("EtatVirementModifieEvent occurred");
        this.etat = event.etat();
    }

    private boolean verifierSolde(String ribSource, double montant) {
        double solde = 10000;
        return montant <= solde;
    }

    private boolean transitionAutorisee(EtatVirement actuel, EtatVirement nouveau) {
        return actuel == EtatVirement.PENDING && nouveau != null && nouveau != EtatVirement.PENDING;
    }
}
