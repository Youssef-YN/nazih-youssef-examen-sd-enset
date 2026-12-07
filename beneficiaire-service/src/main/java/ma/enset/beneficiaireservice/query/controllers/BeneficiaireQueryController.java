package ma.enset.beneficiaireservice.query.controllers;

import ma.enset.beneficiaireservice.query.entities.Beneficiaire;
import ma.enset.beneficiaireservice.query.queries.GetAllBeneficiairesQuery;
import ma.enset.beneficiaireservice.query.queries.GetBeneficiaireByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/beneficiaire")
public class BeneficiaireQueryController {
    private final QueryGateway queryGateway;

    public BeneficiaireQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Beneficiaire>> getAllBeneficiaires() {
        return queryGateway.query(new GetAllBeneficiairesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiaire.class));
    }

    @GetMapping("/{beneficiaireId}")
    public CompletableFuture<Beneficiaire> getBeneficiaire(@PathVariable String beneficiaireId) {
        return queryGateway.query(new GetBeneficiaireByIdQuery(beneficiaireId),
                ResponseTypes.instanceOf(Beneficiaire.class));
    }
}
