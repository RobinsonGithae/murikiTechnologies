package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.murikitechnologies.userAccountsAndAuthentication.dtos.setups.OccupationDto;
import com.murikitechnologies.userAccountsAndAuthentication.enums.Category;
import com.murikitechnologies.userAccountsAndAuthentication.enums.Status;
import com.murikitechnologies.userAccountsAndAuthentication.models.ModeOfIdentity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
@Data
@Builder
public class ClientDto {

    @Schema(name = "Client code", description = "Client unique identifier")
    private Long id;

    @Schema(name = "Client code", description = "Client unique identifier")
   // @JsonIgnore
    private String customerId;

    @Schema(name = "Client firstName", description = "Client client name")
    private String firstName;

    @Schema(name = "Client surname", description = "Client surname")
    private String lastName;

    @Schema(name = "Emailaddress", description = "Client email Address")
    private String emailAddress;

    @Schema(name = "phone number", description = "Client Phone Number")
    private String phoneNumber;

    @Schema(name = "Id number", description = "Client identification number")
    private String idNumber;

    private String physicalAddress;

    private String gender;

    private String pinNumber;

    @JsonIgnore
    private Long partyId;

    @JsonIgnore
    private Long organizationId;

    @Schema(description = "description")
    private String shortDescription;

    @Schema(description = "client type")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long clientTypeId;


    @Schema(description = "client type")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private ClientTypeDto clientType;

    @JsonIgnore
    @Schema(description = "marital status")
    private String maritalStatus;

    @JsonIgnore
    @Schema(description = "The preferrable way to be contacted")
    private String communicationMode;

    @JsonIgnore
    @Schema(description = "pay ment details")
    private PaymentDetailsDto paymentDetails;

    @JsonIgnore
    @Schema(description = "description")
    private AmlDetailsDto wealthDetails;

    @JsonIgnore
    @Schema(description = "description")
    private String staffNumber;

    @JsonIgnore
    @Schema(description = "description")
    private String postalAddress;

    @Schema(description = "Client titles")
    private String clientTitle;

    @Schema(description = "Client passport")
    private String passportNumber;

    @Schema(description = "Date the client was born")
    private LocalDate dateOfBirth;

    @Schema(description = "Date the client will start to use the system")
    private LocalDate withEffectFromDate;

    @Schema(name = "category", description = "Whether client is Individual or Corporate")
    private Category category;

    @Schema(description = "client country details")
    private Long country;

    @Schema(name = "user name", description = "user creating the client")
    private String createdBy;

    @Schema(name = "Client Account")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long accountId;

    @Schema(name = "client Account")
    @JsonIgnore
    private AccountDto account;

    private Status status;

    private ModeOfIdentity modeOfIdentity;

    private Long branchCode;

    @Schema(name = "Occupation Id")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long occupationId;

    @Schema(name = "Client Occupation")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private OccupationDto occupation;
}
