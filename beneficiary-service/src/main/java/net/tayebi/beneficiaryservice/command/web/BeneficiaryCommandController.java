package net.tayebi.beneficiaryservice.command.web;

import lombok.RequiredArgsConstructor;
import net.tayebi.beneficiaryservice.command.commandes.CreateBeneficiaryCommand;
import net.tayebi.beneficiaryservice.dto.CreateBeneficiaryRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> create(@RequestBody CreateBeneficiaryRequest request) {
        return commandGateway.send(new CreateBeneficiaryCommand(
                UUID.randomUUID().toString(),
                request.firstName(),
                request.lastName(),
                request.rib(),
                request.personType()));
    }
}