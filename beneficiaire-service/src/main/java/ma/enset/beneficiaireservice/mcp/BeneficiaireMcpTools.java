package ma.enset.beneficiaireservice.mcp;

import ma.enset.beneficiaireservice.query.dto.BeneficiaireListResponseDTO;
import ma.enset.beneficiaireservice.query.entities.Beneficiaire;
import ma.enset.beneficiaireservice.query.queries.GetAllBeneficiairesQuery;
import ma.enset.beneficiaireservice.query.queries.GetBeneficiaireByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaireMcpTools {
    private final QueryGateway queryGateway;

    public BeneficiaireMcpTools(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @McpTool(description = "Retourne la liste de tous les beneficiaires avec leur id, nom, prenom, RIB et type de personne")
    public List<Beneficiaire> getAllBeneficiaires() {
        return queryGateway.query(new GetAllBeneficiairesQuery(""),
                ResponseTypes.instanceOf(BeneficiaireListResponseDTO.class)).join().beneficiaires();
    }

    @McpTool(description = "Retourne un beneficiaire a partir de son identifiant")
    public Beneficiaire getBeneficiaireById(@McpArg(description = "Identifiant du beneficiaire") String beneficiaireId) {
        return queryGateway.query(new GetBeneficiaireByIdQuery(beneficiaireId),
                ResponseTypes.instanceOf(Beneficiaire.class)).join();
    }
}
