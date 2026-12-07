package ma.enset.virementservice.mcp;

import ma.enset.virementservice.query.dto.VirementListResponseDTO;
import ma.enset.virementservice.query.entities.Virement;
import ma.enset.virementservice.query.queries.GetAllVirementsQuery;
import ma.enset.virementservice.query.queries.GetVirementByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VirementMcpTools {
    private final QueryGateway queryGateway;

    public VirementMcpTools(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @McpTool(description = "Retourne la liste de tous les virements avec leur id, beneficiaireId, RIB source, montant en DH, description, date, type et etat")
    public List<Virement> getAllVirements() {
        return queryGateway.query(new GetAllVirementsQuery(""),
                ResponseTypes.instanceOf(VirementListResponseDTO.class)).join().virements();
    }

    @McpTool(description = "Retourne un virement a partir de son identifiant")
    public Virement getVirementById(@McpArg(description = "Identifiant du virement") String virementId) {
        return queryGateway.query(new GetVirementByIdQuery(virementId),
                ResponseTypes.instanceOf(Virement.class)).join();
    }
}
