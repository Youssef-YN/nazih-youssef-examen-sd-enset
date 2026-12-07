package ma.enset.beneficiaireservice.commands.controllers;

import ma.enset.beneficiaireservice.commands.commands.CreerBeneficiaireCommand;
import ma.enset.beneficiaireservice.commands.dto.CreerBeneficiaireRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/beneficiaire")
public class BeneficiaireCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public BeneficiaireCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/creer")
    public CompletableFuture<String> creerBeneficiaire(@RequestBody CreerBeneficiaireRequestDTO request) {
        return commandGateway.send(new CreerBeneficiaireCommand(
                UUID.randomUUID().toString(),
                request.nom(),
                request.prenom(),
                request.rib(),
                request.type()));
    }

    @GetMapping("/events/{beneficiaireId}")
    public Stream<?> events(@PathVariable String beneficiaireId) {
        return eventStore.readEvents(beneficiaireId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
