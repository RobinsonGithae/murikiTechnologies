
package com.murikitechnologies.userAccountsAndAuthentication.dtos.setups;

import java.io.Serializable;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OccupationDto implements Serializable {

    private Long id;
	
    private String short_description;
	
    private String name;
	
    private Long sector_id;
	
}
