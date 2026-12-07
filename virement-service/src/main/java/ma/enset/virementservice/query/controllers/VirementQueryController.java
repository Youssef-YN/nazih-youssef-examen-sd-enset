package ma.enset.virementservice.query.controllers;

import ma.enset.virementservice.query.entities.Virement;
import ma.enset.virementservice.query.queries.GetAllVirementsQuery;
import ma.enset.virementservice.query.queries.GetVirementByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/virement")
public class VirementQueryController {
    private final QueryGateway queryGateway;

    public VirementQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Virement>> getAllVirements() {
        return queryGateway.query(new GetAllVirementsQuery(),
                ResponseTypes.multipleInstancesOf(Virement.class));
    }

    @GetMapping("/{virementId}")
    public CompletableFuture<Virement> getVirement(@PathVariable String virementId) {
        return queryGateway.query(new GetVirementByIdQuery(virementId),
                ResponseTypes.instanceOf(Virement.class));
    }
}
