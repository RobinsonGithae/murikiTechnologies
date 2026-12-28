
package com.murikitechnologies.userAccountsAndAuthentication.enums;

import java.util.Arrays;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Category {

	Individual("I","Individual"),
	I("I","Individual"),

	Corporate("C","Corporate"),
	C("C","Corporate");
	
	private String code;
	
	private String name;

	public static Category get(String statusCode){
		return Arrays.stream(values()).filter(status -> status.getCode().equals(statusCode) ).findFirst().orElse(null);
	}

	public static Category getName(String statusCode){
		return Arrays.stream(values()).filter(status -> status.getName().equals(statusCode) ).findFirst().orElse(null);
	}

	public static Category getCategoryByName(String name){
		return Arrays.stream(values()).filter(category -> category.getName().equals(name)).findFirst().orElse(null);
	}
	
}
