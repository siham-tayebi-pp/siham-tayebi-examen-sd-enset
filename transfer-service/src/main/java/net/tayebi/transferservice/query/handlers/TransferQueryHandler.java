package net.tayebi.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import net.tayebi.transferservice.query.entities.TransferView;
import net.tayebi.transferservice.query.queries.GetAllTransfersQuery;
import net.tayebi.transferservice.query.queries.GetTransferByIdQuery;
import net.tayebi.transferservice.query.repository.TransferViewRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TransferQueryHandler {

    private final TransferViewRepository repository;

    @QueryHandler
    public List<TransferView> handle(GetAllTransfersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public TransferView handle(GetTransferByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new IllegalArgumentException("Virement introuvable : " + query.getId()));
    }
}