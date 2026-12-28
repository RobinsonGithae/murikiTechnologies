/**
 *
 *
 */
package com.murikitechnologies.userAccountsAndAuthentication.dtos.setups;

import java.io.Serializable;

import lombok.Builder;
import lombok.Data;

/**
 * @author
 * @Since v1.0.0
 *
 */
@Data
@Builder
public class SectorDto implements Serializable {
	
    private Long id;
	
    private String short_description;
	
    private String name;
	
}
