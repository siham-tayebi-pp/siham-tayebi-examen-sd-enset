package net.tayebi.transferservice.dto;


import net.tayebi.transferservice.enums.TransferStatus;

public record ChangeTransferStateRequest(String transferId, TransferStatus targetStatus) {}
