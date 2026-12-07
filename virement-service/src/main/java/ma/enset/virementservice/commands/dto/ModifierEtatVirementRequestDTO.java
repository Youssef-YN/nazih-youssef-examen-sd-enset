package ma.enset.virementservice.commands.dto;

import ma.enset.virementservice.enums.EtatVirement;

public record ModifierEtatVirementRequestDTO(String virementId, EtatVirement etat) {
}
