package com.murikitechnologies.userAccountsAndAuthentication.dtos;


import com.murikitechnologies.userAccountsAndAuthentication.enums.Gender;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@io.swagger.v3.oas.annotations.media.Schema(name = "Client Title", description = "Defining available client titles")
public class ClientTitleDto {

    @Schema(name = "Unique identifier", description = "client title code")
    private Long id;

    @Schema(name = "short description")
    private String shortDescription;

    @Schema(name = "short description")
    private String description;

    @Schema(name = "gender", description = "The gender that uses the title")
    private Gender gender;
    
    @Schema(name = "organizationId", description = "Organization ID")
    private Long organizationId;
}
