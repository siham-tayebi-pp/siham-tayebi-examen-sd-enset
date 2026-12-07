package net.tayebi.transferservice.query.web;

import lombok.RequiredArgsConstructor;
import net.tayebi.transferservice.query.entities.TransferView;
import net.tayebi.transferservice.query.queries.GetAllTransfersQuery;
import net.tayebi.transferservice.query.queries.GetTransferByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/transfers")
@RequiredArgsConstructor
public class TransferQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<TransferView>> all() {
        return queryGateway.query(new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(TransferView.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<TransferView> byId(@PathVariable String id) {
        return queryGateway.query(new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(TransferView.class));
    }
}
