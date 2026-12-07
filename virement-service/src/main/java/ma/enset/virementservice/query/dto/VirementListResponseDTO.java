package ma.enset.virementservice.query.dto;

import ma.enset.virementservice.query.entities.Virement;

import java.util.List;

public record VirementListResponseDTO(List<Virement> virements) {
}
