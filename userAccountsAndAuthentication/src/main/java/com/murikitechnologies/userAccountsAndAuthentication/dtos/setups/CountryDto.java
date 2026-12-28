/**
 * 2026-11-10
 */
package com.murikitechnologies.userAccountsAndAuthentication.dtos.setups;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * @author
 *
 */
@Data
@AllArgsConstructor
@Builder
@Schema(name = "Country", description = "Country details")
public class CountryDto implements Serializable {

    private Long id;

    private String short_description;

    private String name;

}
