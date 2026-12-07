package net.tayebi.transferservice.command.web;
import lombok.RequiredArgsConstructor;
import net.tayebi.transferservice.command.commandes.ChangeTransferStateCommand;
import net.tayebi.transferservice.command.commandes.CreateTransferCommand;
import net.tayebi.transferservice.dto.ChangeTransferStateRequest;
import net.tayebi.transferservice.dto.CreateTransferRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/transfers")
@RequiredArgsConstructor
public class TransferCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> create(@RequestBody CreateTransferRequest r) {
        return commandGateway.send(new CreateTransferCommand(
                UUID.randomUUID().toString(),
                r.beneficiaryId(),
                r.sourceRib(),
                r.amount(),
                r.description(),
                Instant.now(),
                r.type()));
    }

    @PutMapping("/changeState")
    public CompletableFuture<String> changeState(@RequestBody ChangeTransferStateRequest r) {
        return commandGateway.send(new ChangeTransferStateCommand(r.transferId(), r.targetStatus()));
    }
}
