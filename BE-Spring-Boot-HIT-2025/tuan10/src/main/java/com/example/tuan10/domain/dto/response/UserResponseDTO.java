package com.example.tuan10.domain.dto.response;

import com.example.tuan10.domain.dto.common.DateAuditingDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import javax.persistence.Column;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO extends DateAuditingDTO {

    private String username;

    private String password;

    private String email;

    private String phone;

    private String name;

}
