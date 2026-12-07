package ma.enset.beneficiaireservice.query.handlers;

import ma.enset.beneficiaireservice.query.entities.Beneficiaire;
import ma.enset.beneficiaireservice.query.queries.GetAllBeneficiairesQuery;
import ma.enset.beneficiaireservice.query.queries.GetBeneficiaireByIdQuery;
import ma.enset.beneficiaireservice.query.repository.BeneficiaireRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaireQueryHandler {
    private final BeneficiaireRepository beneficiaireRepository;

    public BeneficiaireQueryHandler(BeneficiaireRepository beneficiaireRepository) {
        this.beneficiaireRepository = beneficiaireRepository;
    }

    @QueryHandler
    public List<Beneficiaire> on(GetAllBeneficiairesQuery query) {
        return beneficiaireRepository.findAll();
    }

    @QueryHandler
    public Beneficiaire on(GetBeneficiaireByIdQuery query) {
        return beneficiaireRepository.findById(query.beneficiaireId())
                .orElseThrow(() -> new RuntimeException("Beneficiaire introuvable"));
    }
}
