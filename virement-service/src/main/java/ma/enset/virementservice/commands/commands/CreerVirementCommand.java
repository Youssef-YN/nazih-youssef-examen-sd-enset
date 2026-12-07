package ma.enset.virementservice.commands.commands;

import ma.enset.virementservice.enums.TypeVirement;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreerVirementCommand(
        @TargetAggregateIdentifier String id,
        String beneficiaireId,
        String ribSource,
        double montant,
        String description,
        TypeVirement type) {
}
