package net.tayebi.beneficiaryservice.dto;


import net.tayebi.beneficiaryservice.enums.PersonType;

public record CreateBeneficiaryRequest(String firstName, String lastName, String rib, PersonType personType) {}
