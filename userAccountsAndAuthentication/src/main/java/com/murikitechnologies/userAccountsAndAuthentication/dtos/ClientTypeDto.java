package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import com.murikitechnologies.userAccountsAndAuthentication.enums.Category;
import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author
 * @version since 1.0
 */

@Builder
@NoArgsConstructor
@AllArgsConstructor
@io.swagger.v3.oas.annotations.media.Schema(name = "client type", description = "Definition of client types")
@Data
public class ClientTypeDto {

    @Schema(name = "type code", description = "Unique identifier")
    private Long code;

    @Schema(name = "name", description = "name of the client type")
    private String clientTypeName;

    @Schema(name = "Client type category", description = "Identify whether the type is an Individual or Corporate type")
    private Category category;

    @Schema(name = "decription",description = "details about the client type")
    private String description;

    @Schema(name = "code type", description = "conjunction of code and category")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String type;

    @Schema(name = "client person",description = "client is human or not")
    private YesNo person;
    
    @Schema(name = "organizationId",description = "Organization ID")
    private Long organizationId; 
}
