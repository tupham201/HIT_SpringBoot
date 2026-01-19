package com.example.tuan10.domain.dto.response;

import com.example.tuan10.constant.CommontConstant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Getter
@Setter
@NoArgsConstructor
public class LoginResponseDTO {

    private String tokenType = CommontConstant.BEARER_TOKEN;

    private String accessToken;

    private String refreshToken;

    private String id;

    private Collection<? extends GrantedAuthority> authority ;

    public LoginResponseDTO(String accessToken, String refreshToken, String id, Collection<? extends GrantedAuthority> authority){
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.id = id;
        this.authority = authority;
    }
}
