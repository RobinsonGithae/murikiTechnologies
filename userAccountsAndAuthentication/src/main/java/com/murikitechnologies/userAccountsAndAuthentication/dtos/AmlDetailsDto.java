/**
 *
 *
 */
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.murikitechnologies.userAccountsAndAuthentication.enums.MaritalStatus;
import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;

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
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AmlDetailsDto implements Serializable {
	
    private Long id;

    private Long nationality_country_id;

    private Long citizenship_country_id;

    private String funds_source;
	
    private YesNo is_employed;

    private YesNo is_self_employed;

    private MaritalStatus marital_status;
	
    private Long occupation_id;
	
    private Long sector_id;
	
    private String tradingName;

    private String registeredName;

    private String certificate_registration_number;

    private String certificate_year_of_registration;

    private Long source_of_wealth_id;

    private Long parent_country_id;

    private Long operating_country_id;
	
    private YesNo cr_form_required;
	
    private Long cr_form_year;

    private Long partyAccountId;

    private String insurancePurpose;

    private String premiumFrequency;

    private String distributeChannel;

}
