
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import com.murikitechnologies.userAccountsAndAuthentication.enums.Category;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Paul
 * @Since v1.0.0
 *
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@io.swagger.v3.oas.annotations.media.Schema(name = "Party Account", description = "Details about a party account")
@JsonInclude(content = Include.NON_NULL)
public class AccountDto implements Serializable{

	@Schema(name = "id", description = "The unique identifier")
	private Long id;

	@Schema(name = "account_type_id", description = "The account type identifier")
	private BigDecimal accountTypeId;

	@Schema(name = "party_id", description = "The party identifier")
	private Long partyId;

	@Schema(name = "effective_date_from", description = "The date the account was registerd")
	private Date effectiveDateFrom;

	@Schema(name = "effective_date_to", description = "The date the account was de-registered")
	private Date effectiveDateTo;

	@Schema(name = "category", description = "Whether the account is Individual or Corporate")
	private Category category;

	@Schema(name = "accountCode", description = "The unique identifier of the entity role")
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private Long accountCode;

	@Schema(name = "party type", description="Type of party account to be defined/the role assigned to account")
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private PartyTypeDto partyType;

	@Schema(name = "party type", description="Type of party account to be defined/the role assigned to account")
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private Long partyTypeId;

	@Schema(name = "kycInfo", description = "ACcount KYC Information")
	private AccountKycDto kycInfo;
	
	@Schema(name = "organizationId", description="Organization ID")
	private Long organizationId;
	
	@Schema(name = "organizationGroupId", description="Organization Group ID")
	private Long organizationGroupId;
}
