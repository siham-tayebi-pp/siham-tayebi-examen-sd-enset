package net.tayebi.beneficiaryservice.command.aggregates;

import net.tayebi.beneficiaryservice.command.commandes.CreateBeneficiaryCommand;
import net.tayebi.beneficiaryservice.command.events.BeneficiaryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;
    private String rib;

    public BeneficiaryAggregate() {}

    // Fonction de décision : vérifie les règles métier puis émet l'événement
    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        if (command.getFirstName() == null || command.getFirstName().isBlank())
            throw new IllegalArgumentException("Le prénom est obligatoire");
        if (command.getLastName() == null || command.getLastName().isBlank())
            throw new IllegalArgumentException("Le nom est obligatoire");
        if (!isValidRib(command.getRib()))
            throw new IllegalArgumentException("RIB invalide : " + command.getRib());

        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getFirstName(),
                command.getLastName(),
                command.getRib(),
                command.getPersonType()));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.getId();
        this.rib = event.getRib();
    }
    private boolean isValidRib(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }
}
