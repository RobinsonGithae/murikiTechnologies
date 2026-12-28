/**
 * Robin
 *
 */
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import java.io.Serializable;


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
@Schema(name = "ModeOfIdentityDto", description = "Details about a party mode of identity")
public class ModeOfIdentityDto implements Serializable{
	
	@Schema(name = "id", description = "The unique identifier")
    private Long id;

	@Schema(name = "organization_id", description = "The Organization ID that issued the identification document")
	private Long organizationId;

	@Schema(name = "name", description = "The mode of identification value/number")
    private String name;

	@Schema(name = "Identity format", description = "Format to be used for the id format specified")
	private String identityFormat;

	@Schema(name = "Error", description = "Error to be displayed if the format is wrong")
	private String identityFormatError;
}
