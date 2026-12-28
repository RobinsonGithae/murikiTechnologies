
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import com.murikitechnologies.userAccountsAndAuthentication.enums.OrganizationType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@AllArgsConstructor
@Data
@Schema( description = "Organization details")
public class OrganizationDto {

	private Long id;

    private String short_description;

    private String name;

    private String license_number;

    private String pin_number;

    private String motto;

    private OrganizationType organization_type;

    private Long currency_id;
    
    private AddressDto address;

    private String registrationNo;

    private String vatNumber;

    private String webAddress;

    private String emailAddress;

    private String faxNumber;

    private String primarymobileNumber;

    private String physicalAddress;

    private String postalCode;

    private Long manager;

    private String secondaryMobileNumber;

    private String primaryTelephoneNo;

    private String secondaryTelephoneNo;

    private Long countryId;

    private Long addressId;

    private Long townId;

    private Long stateId;
    
    private Long groupId;
    
}
