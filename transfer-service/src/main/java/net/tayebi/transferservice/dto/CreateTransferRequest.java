package net.tayebi.transferservice.dto;

import net.tayebi.transferservice.enums.TransferType;

public record CreateTransferRequest(String beneficiaryId, String sourceRib, double amount,
                                    String description, TransferType type) {}
