package com.murikitechnologies.userAccountsAndAuthentication.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum YesNo {
   // YES("Y"),NO("N");
    YES("Y","Yes"),
    Y("Y","Yes"),
    NO("N","No"),
    N("N","No");

    private final String value;
    private final String description;

}
