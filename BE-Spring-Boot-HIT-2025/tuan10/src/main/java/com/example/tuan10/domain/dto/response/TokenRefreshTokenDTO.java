package com.example.tuan10.domain.dto.response;

import com.example.tuan10.constant.CommontConstant;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor

public class TokenRefreshTokenDTO {

    private String tokenType = CommontConstant.BEARER_TOKEN;

    private String accessToken;

    private String refreshToken;

    public TokenRefreshTokenDTO(String accessToken, String refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

}
