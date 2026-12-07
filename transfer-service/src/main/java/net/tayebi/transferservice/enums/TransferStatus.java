package net.tayebi.transferservice.enums;


public enum TransferStatus {
    PENDING, EXECUTED, REJECTED, CANCELED;

    public boolean canTransitionTo(TransferStatus target) {
        if (this != PENDING) return false;
        return target == EXECUTED || target == REJECTED || target == CANCELED;
    }
}
