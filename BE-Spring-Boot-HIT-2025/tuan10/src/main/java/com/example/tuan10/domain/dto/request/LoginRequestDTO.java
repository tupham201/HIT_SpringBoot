package com.example.tuan10.domain.dto.request;

import com.example.tuan10.constant.ErrorMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class LoginRequestDTO {
    @NotBlank(message = ErrorMessage.NOT_BLANK_FIELD)
    private String emailOrPhone;

    @NotBlank(message = ErrorMessage.NOT_BLANK_FIELD)
    private String password;
}
