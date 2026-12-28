package com.murikitechnologies.userAccountsAndAuthentication.enums;

import java.util.Arrays;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Gender {
    MALE("M","MALE"),
    M("M","MALE"),
    FEMALE("F","FEMALE"),
    F("F","FEMALE"),
    BOTH("B","BOTH"),
    B("B","BOTH");

    private String code;

    private String name;

    public static Gender get(String value){
        return Arrays.stream(values()).filter(gender -> gender.getCode().equals(value) || gender.getName().equalsIgnoreCase(value)).findFirst().orElse(null);
    }
}
