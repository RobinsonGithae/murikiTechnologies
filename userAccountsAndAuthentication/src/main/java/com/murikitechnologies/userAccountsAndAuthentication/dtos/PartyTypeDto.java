
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import java.io.Serializable;

import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 
 * @Since v1.0.0
 *
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "PartyTypeDto", description = "Details about a party type")
public class PartyTypeDto implements Serializable{
	
	@Schema(name = "id", description = "The unique identifier")
    private Long id;

	@Schema(name = "organization_id", description = "The Organization ID that issued the identification document")
	private Long organizationId;

	@Schema(name = "type_name", description = "The Party type name")
    private String partyTypeName;

	@Schema(name = "Short Desc", description = "The Party type short description")
	private String partyTypeShtDesc;

	@Schema(name = "visible", description = "Whether Party type is visible or not")
	private YesNo partyTypeVisible;

	@Schema(name = "level", description = "Priority of the party Type")
	private Long partyTypeLevel;
}
