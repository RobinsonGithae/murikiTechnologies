package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.murikitechnologies.userAccountsAndAuthentication.dtos.setups.CountryDto;
import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "AML Details", description = "AML details of a Party Account (CORPORATE)")
public class OrganizationAmlDetailsDto {

    private Long id;

    private String tradingName;

    private String registeredName;

    private String certificate_registration_number;

    private String certificate_year_of_registration;

    private Long source_of_wealth_id;

    private String funds_source;

    private Long parent_country_id;

    private Long operating_country_id;

    private YesNo cr_form_required;

    private Long cr_form_year;

    private Long partyAccountId;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private CountryDto parentCountry;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private CountryDto operatingCountry;

//    private String insurancePurpose;
//
//    private String premiumFrequency;
//
//    private String distributeChannel;
}
