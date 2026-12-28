package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@Builder
@RequiredArgsConstructor
@AllArgsConstructor
@io.swagger.v3.oas.annotations.media.Schema(name = "Party Account KYC", description = "KYC Data about a party account")
@JsonInclude(content = Include.NON_NULL)
public class AccountKycDto implements Serializable {

	@Schema(name = "id", description = "The unique identifier")
    private Long id;

    @Schema(name = "name", description = "The name of the Account")
    private String name;

    @Schema(name = "shortDesc", description = "Account's short description")
    private String shortDesc;

    @Schema(name = "emailAddress", description = "Account's email address")
    private String emailAddress;

    @Schema(name = "phone number", description = "Account's Phone Number")
    private String phoneNumber;

}
