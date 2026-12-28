package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;


import com.murikitechnologies.userAccountsAndAuthentication.enums.PersonRelationship;
import com.murikitechnologies.userAccountsAndAuthentication.models.ModeOfIdentity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author
 * @Since
 *
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NextOfKinDetailsDto implements Serializable{

    private Long id;
	
    private String fullName;

    @Schema(name = "mode of identity Id", description = "unique identifier for mode of Identity")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long modeOfIdentityId;

    @Schema(name = "mode of identity", description = "details of mode of identity")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private ModeOfIdentity modeOfIdentity;
	
    private String identityNumber;
	
    private String emailAddress;
	
    private String phoneNumber;
	
    private String smsNumber;
	
    private PersonRelationship relationship;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long accountId;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private com.murikitechnologies.userAccountsAndAuthentication.dtos.AccountDto account;
}
