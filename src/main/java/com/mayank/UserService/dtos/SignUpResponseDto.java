package com.mayank.UserService.dtos;

import com.mayank.UserService.models.Role;
import com.mayank.UserService.models.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SignUpResponseDto {

    private String name;
    private String email;
    private List<Role> roles;

    public static SignUpResponseDto from(User user){
        SignUpResponseDto responseDto = new SignUpResponseDto();
        responseDto.setEmail(user.getEmail());
        responseDto.setName(user.getName());
        responseDto.setRoles(user.getRoles());
        return responseDto;
    }
}
