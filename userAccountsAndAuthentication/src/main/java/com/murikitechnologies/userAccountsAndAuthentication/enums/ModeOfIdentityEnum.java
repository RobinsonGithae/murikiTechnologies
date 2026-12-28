/**
 *
 *
 */
package com.murikitechnologies.userAccountsAndAuthentication.enums;

import java.util.Arrays;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author
 * @Since v1.0.0
 *
 */
@Getter
@AllArgsConstructor
public enum ModeOfIdentityEnum {
	
	NATIONAL_ID("National ID"),
	PASSPORT_NUMBER("Passport Number"),
	TAX_NUMBER("Tax Number"),
	DRIVERS_LICENCE("Driver's License Number"),
	ALIEN_NUMBER("Alien Number"),
	HUDUMA_NUMBER("Huduma Number"),
	BIRTH_CERT_NUMBER("Birth Cert No"),
	CERT_OF_INCOP_NUMBER("Cert of Incop No"),
	REGISTRATION_NUMBER("Registration Number");
	
	private String name;

	public  static ModeOfIdentityEnum getByName(String name) {
		return Arrays.stream(values()).filter(modeOfIdentityEnum -> modeOfIdentityEnum.getName().equals(name)).findFirst().orElse(null);
	}

	public static ModeOfIdentityEnum getByEnumName(String enumName){
		return Arrays.stream(values()).filter(modeOfIdentityEnum -> enumName.equalsIgnoreCase(modeOfIdentityEnum.toString())).findFirst().orElse(null);
	}
}
