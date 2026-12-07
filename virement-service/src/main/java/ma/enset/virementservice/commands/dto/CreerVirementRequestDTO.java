package ma.enset.virementservice.commands.dto;

import ma.enset.virementservice.enums.TypeVirement;

public record CreerVirementRequestDTO(String beneficiaireId, String ribSource, double montant, String description, TypeVirement type) {
}
