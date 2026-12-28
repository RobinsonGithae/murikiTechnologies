/**
 *
 *
 */
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author
 * @Since v1.0.0
 *
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContactDetailsDto {

    @Schema(name = "id", description = "Contact details unique identifier")
    private Long id;

    @Schema(name = "Contact details title", description = "title of the contact person")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private com.murikitechnologies.userAccountsAndAuthentication.dtos.ClientTitleDto title;

    @Schema(name = "Contact details title", description = "title of the contact person")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String titleShortDescription;

    @Schema(name = "document verification", description = "Verify whether any documents for the contact were received")
    private YesNo receivedDocuments;

    @io.swagger.v3.oas.annotations.media.Schema(name = "Contact details email", description = "Contact details email")
    @Email
    private String emailAddress;

    @Schema(name = "Contact details SMS number", description = "Number to be used for sending SMS")
    private String smsNumber;

    @Schema(name = "Contact details phone number", description = "Number to be used for calls")
    private String phoneNumber;

    @Schema(name = "Preferred Contact Channel", description = "Channel preferred for communication e.g EMAIL, SMS")
    private String preferredChannel;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(name = "Account details", description = "The contact details are for this account")
    private AccountDto account;

    @Schema(name = "Account details", description = "The contact details are for this account")
    private Long accountId;
}
