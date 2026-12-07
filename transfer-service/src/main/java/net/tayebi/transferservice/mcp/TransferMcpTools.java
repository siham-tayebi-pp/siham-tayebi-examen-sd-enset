package net.tayebi.transferservice.mcp;

import lombok.RequiredArgsConstructor;
import net.tayebi.transferservice.query.entities.TransferView;
import net.tayebi.transferservice.query.repository.TransferViewRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TransferMcpTools {

    private final TransferViewRepository repository;

    @McpTool(description = "Liste tous les virements")
    public List<TransferView> getAllTransfers() {
        return repository.findAll();
    }

    @McpTool(description = "Trouve un virement par son identifiant")
    public TransferView findTransferById(@McpToolParam(description = "Identifiant du virement") String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Virement introuvable : " + id));
    }
}