package net.tayebi.transferservice.command.aggregates;
import net.tayebi.transferservice.command.commandes.ChangeTransferStateCommand;
import net.tayebi.transferservice.command.commandes.CreateTransferCommand;
import net.tayebi.transferservice.command.events.TransferCreatedEvent;
import net.tayebi.transferservice.command.events.TransferStateChangedEvent;
import net.tayebi.transferservice.enums.TransferStatus;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private String id;
    private TransferStatus status;
    private double amount;

    public TransferAggregate() {}

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        if (command.getAmount() <= 100)
            throw new IllegalArgumentException("Le montant doit être strictement supérieur à 100 DH");

        double balance = getAccountBalance(command.getSourceRib());
        if (balance < command.getAmount())
            throw new IllegalStateException("Solde insuffisant : " + balance + " DH");

        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.getId(),
                command.getBeneficiaryId(),
                command.getSourceRib(),
                command.getAmount(),
                command.getDescription(),
                command.getDate(),
                command.getType()));
    }

    @CommandHandler
    public void handle(ChangeTransferStateCommand command) {
        if (!status.canTransitionTo(command.getTargetStatus()))
            throw new IllegalStateException(
                    "Transition interdite : " + status + " -> " + command.getTargetStatus());

        AggregateLifecycle.apply(new TransferStateChangedEvent(
                id, status, command.getTargetStatus()));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.getId();
        this.amount = event.getAmount();
        this.status = TransferStatus.PENDING;
    }

    @EventSourcingHandler
    public void on(TransferStateChangedEvent event) {
        this.status = event.getNewStatus();
    }

    private double getAccountBalance(String rib) {
        return 5000.0;
    }
}
