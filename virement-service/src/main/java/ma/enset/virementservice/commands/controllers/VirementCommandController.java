package ma.enset.virementservice.commands.controllers;

import ma.enset.virementservice.commands.commands.CreerVirementCommand;
import ma.enset.virementservice.commands.commands.ModifierEtatVirementCommand;
import ma.enset.virementservice.commands.dto.CreerVirementRequestDTO;
import ma.enset.virementservice.commands.dto.ModifierEtatVirementRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/virement")
public class VirementCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public VirementCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/creer")
    public CompletableFuture<String> creerVirement(@RequestBody CreerVirementRequestDTO request) {
        return commandGateway.send(new CreerVirementCommand(
                UUID.randomUUID().toString(),
                request.beneficiaireId(),
                request.ribSource(),
                request.montant(),
                request.description(),
                request.type()));
    }

    @PutMapping("/etat")
    public CompletableFuture<String> modifierEtat(@RequestBody ModifierEtatVirementRequestDTO request) {
        return commandGateway.send(new ModifierEtatVirementCommand(request.virementId(), request.etat()));
    }

    @GetMapping("/events/{virementId}")
    public Stream<?> events(@PathVariable String virementId) {
        return eventStore.readEvents(virementId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
