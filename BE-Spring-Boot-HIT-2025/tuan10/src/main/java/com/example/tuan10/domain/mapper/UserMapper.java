package com.example.tuan10.domain.mapper;

import com.example.tuan10.domain.dto.request.CreateUserDTO;
import com.example.tuan10.domain.dto.response.UserResponseDTO;
import com.example.tuan10.domain.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(CreateUserDTO createUserDTO);

    List<UserResponseDTO> toUserResponseDTOList(List<User> userList);

    @Mappings({
            @Mapping(target = "roleName", source = "user.role.name")
    })
    UserResponseDTO toUserResponseDTO(User user);


}
