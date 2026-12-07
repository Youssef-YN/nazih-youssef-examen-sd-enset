package ma.enset.virementservice.query.handlers;

import ma.enset.virementservice.query.dto.VirementListResponseDTO;
import ma.enset.virementservice.query.entities.Virement;
import ma.enset.virementservice.query.queries.GetAllVirementsQuery;
import ma.enset.virementservice.query.queries.GetVirementByIdQuery;
import ma.enset.virementservice.query.repository.VirementRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
public class VirementQueryHandler {
    private final VirementRepository virementRepository;

    public VirementQueryHandler(VirementRepository virementRepository) {
        this.virementRepository = virementRepository;
    }

    @QueryHandler
    public VirementListResponseDTO on(GetAllVirementsQuery query) {
        return new VirementListResponseDTO(virementRepository.findByDescriptionContainsIgnoreCase(query.keyword()));
    }

    @QueryHandler
    public Virement on(GetVirementByIdQuery query) {
        return virementRepository.findById(query.virementId())
                .orElseThrow(() -> new RuntimeException("Virement introuvable"));
    }
}
