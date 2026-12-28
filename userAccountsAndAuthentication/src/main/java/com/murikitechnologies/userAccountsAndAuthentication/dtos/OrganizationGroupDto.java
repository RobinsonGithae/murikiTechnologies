
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import com.murikitechnologies.userAccountsAndAuthentication.enums.OrganizationType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@Builder
@AllArgsConstructor
@Data
@RequiredArgsConstructor
@Schema(description = "Organization Group details")
public class OrganizationGroupDto {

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
}
