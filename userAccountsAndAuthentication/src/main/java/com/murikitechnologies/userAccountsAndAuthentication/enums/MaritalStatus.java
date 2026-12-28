/**
 *
 *
 */
package com.murikitechnologies.userAccountsAndAuthentication.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author
 * @Since v1.0.0
 */
@Getter
@AllArgsConstructor
public enum MaritalStatus {
	
	SINGLE("Single"),
	MARRIED("Married"),
	WIDOWED("Widowed"),
	SEPERATED("Seperated"),
	UNKOWN("Unknown");
	
	private String name;

}
