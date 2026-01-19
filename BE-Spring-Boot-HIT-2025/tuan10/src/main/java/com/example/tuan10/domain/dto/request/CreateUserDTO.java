package com.example.tuan10.domain.dto.request;

import com.example.tuan10.constant.ErrorMessage;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

public class CreateUserDTO {
    @NotNull(message = ErrorMessage.INVALID_SOMETHING_FIELD_IS_REQUIRED)
    private String username;

    @NotNull(message = ErrorMessage.INVALID_SOMETHING_FIELD_IS_REQUIRED)
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=\\S+$).{8,}$",message = ErrorMessage.INVALID__FORMAT_PASSWORD)
    private String password;

    @NotNull(message = ErrorMessage.NOT_BLANK_FIELD)
    private String name;
}
