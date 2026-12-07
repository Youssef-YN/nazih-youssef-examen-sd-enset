package ma.enset.virementservice.commands.commands;

import ma.enset.virementservice.enums.EtatVirement;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ModifierEtatVirementCommand(@TargetAggregateIdentifier String id, EtatVirement etat) {
}
