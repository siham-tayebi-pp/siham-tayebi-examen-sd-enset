package net.tayebi.beneficiaryservice.mcp;



import lombok.RequiredArgsConstructor;
import net.tayebi.beneficiaryservice.query.entities.BeneficiaryView;
import net.tayebi.beneficiaryservice.query.repository.BeneficiaryViewRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BeneficiaryMcpTools {

    private final BeneficiaryViewRepository repository;

    @org.springframework.ai.mcp.annotation.McpTool(description = "Liste tous les bénéficiaires")
    public List<BeneficiaryView> getAllBeneficiaries() {
        return repository.findAll();
    }

    @McpTool(description = "Trouve un bénéficiaire par son identifiant")
    public BeneficiaryView findBeneficiaryById(@McpToolParam(description = "Identifiant du bénéficiaire") String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Bénéficiaire introuvable : " + id));
    }
}