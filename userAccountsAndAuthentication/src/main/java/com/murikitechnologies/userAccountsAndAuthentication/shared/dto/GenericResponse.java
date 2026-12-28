package com.murikitechnologies.userAccountsAndAuthentication.shared.dto;

import lombok.*;

@Data
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse<T> {
    private String message;
    private ResponseStatusEnum status;
    private T data;
    private String debugMessage;
}
