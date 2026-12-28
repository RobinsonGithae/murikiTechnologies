
package com.murikitechnologies.userAccountsAndAuthentication.enums;

import java.util.Arrays;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Status {
	
	ACTIVE("A","Active"),
//	A("A","Active"),
	INACTIVE("I","Inactive"),
//	I("I","Inactive"),
	BLACKLISTED("B","Blacklisted"),
//	B("B","Blacklisted"),
	READY("R","Ready"),
//	R("R","Ready"),
	SUSPENDED("S", "Suspended"),
//	S("S", "Suspended"),
	DRAFT("D","Draft"),
//	D("D","Draft"),
	UNKNOWN("U","Unkown"),
//	U("U","Unkown"),
	YES("Y", "YES");
//	Y("Y", "Y"),
//	N("N", "No");

	
	private final String code;
	
	private final String name;

	public static Status get(String statusCode){
		return Arrays.stream(values()).filter(status -> status.getCode().equals(statusCode) ).findFirst().orElse(null);
	}

}
