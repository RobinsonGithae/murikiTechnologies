package com.murikitechnologies.userAccountsAndAuthentication.shared.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;


@AllArgsConstructor
@Getter
public enum ResponseStatusEnum {
    ERROR, SUCCESS, PARTIAL_SUCCESS
}
