package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;


import com.murikitechnologies.userAccountsAndAuthentication.dtos.setups.OccupationDto;
import com.murikitechnologies.userAccountsAndAuthentication.enums.Category;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Party Account Personal Details", description = "Basic Details about a party account")
@JsonInclude(content = JsonInclude.Include.NON_NULL)
public class AccountDetailsDto {

    @Schema(name = "organizationId", description = "The party accounts' organizaton Id")
    private Long organizationId;

    @Schema(name = "accountId", description = "The party account's Id")
    private Long accountId;

    @Schema(name = "name", description = "The full name of the Account")
    private String name;

    @Schema(name = "emailAddress", description = "The Account's email address")
    private String emailAddress;

    @Schema(name = "phone number", description = "The Account's Phone Number")
    private String phoneNumber;

    @Schema(name = "category", description = "The Account's category as Individual or Corporate")
    private Category category;

    @Schema(name = "passport number", description = "The Account's passport number")
    private String passportNo;

    @Schema(name = "title", description = "The Account's Title e.g MR, MRS, MS, DR")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private ClientTitleDto title;

    @Schema(name = "titleId", description = "The Title id, a unique identify for titles")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long titleId;

    @Schema(name = "dob", description = "Account's Date of Birth in dd-MM-YYYY Format")
    @JsonFormat(pattern = "dd-MM-YYYY")
    private Date dob;

    @Schema(name = "physicalAddress", description = "Account's physical address")
    private String physicalAddress;

    @Schema(name = "modeOfIdentityId", description = "Mode of Identity Id")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long modeOfIdentityId;

    @Schema(name = "modeOfIdentity", description = "Mode Of Identity")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private ModeOfIdentityDto modeOfIdentity;

    @Schema(name = "identityNumber", description = "Account's identification number")
    private String identityNumber;

    @Schema(name = "occupation", description = "Account's occupation")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long occupationId;

    @Schema(name = "occupation", description = "Account's occupation")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private OccupationDto occupation;

    @Schema(name = "pinNumber", description = "Account's PIN Number")
    private String pinNumber;

    @Schema(name = "account type",
            description = "The account type for the entity. Client types for client.. " +
            "account type for intermediaries and service providers type for service providers")
    private Long accountType;

    @Schema(name = "Department Id", description = "The department of the staff, for a staff account.")
    private Long departmentId;

    @Schema(name = "Supervisor Id", description = "The supervisor of the staff for a  staff account.")
    private Long supervisorId;
}
