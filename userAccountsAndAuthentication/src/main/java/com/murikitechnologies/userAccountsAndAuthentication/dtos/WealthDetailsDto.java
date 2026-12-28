package com.murikitechnologies.userAccountsAndAuthentication.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.murikitechnologies.userAccountsAndAuthentication.dtos.setups.CountryDto;
import com.murikitechnologies.userAccountsAndAuthentication.dtos.setups.OccupationDto;
import com.murikitechnologies.userAccountsAndAuthentication.dtos.setups.SectorDto;
import com.murikitechnologies.userAccountsAndAuthentication.enums.MaritalStatus;
import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Wealth Details", description = "Wealth details of a Party Account (NON-CORPORATE)")
public class WealthDetailsDto implements Serializable {
    private Long id;

    private Long nationality_country_id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private CountryDto nationalityCountry;

    private Long citizenship_country_id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private CountryDto citizenshipCountry;

    private String funds_source;

    private Long source_of_funds_id;

    private Long sector_id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private SectorDto sector;

    private Long partyAccountId;

    private Long occupation_id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private OccupationDto occupation;

    private YesNo is_employed;

    private YesNo is_self_employed;

    private MaritalStatus marital_status;

//    private String insurancePurpose;
//
//    private String premiumFrequency;
//
//    private String distributeChannel;
}
