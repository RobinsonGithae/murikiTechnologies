
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;



import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
@Schema(description = "Address details")
public class AddressDto implements Serializable{
	
    private Long id;
	
	 private String box_number;
	 
	 private String postal_code;
	 
	 private Long town_id;
	 
	 private Long state_id;
	 
	 private Long country_id;
	 
	 private String physical_address;
	 
	 private String residential_address;
	 
	 private String road;
	 
	 private String estate;
	 
	 private String house_number;
	 
	 private YesNo is_utility_address;

	 private byte[] utility_address_proof;
	 
	 private String fax;

	 private String zip;

	 private String phoneNumber;

	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	 private AccountDto account;

//	 @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@JsonIgnore
	 private Long accountId;
}
