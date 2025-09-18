package com.mayank.UserService.dtos;

import com.mayank.UserService.models.Token;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TokenResponseDto {

    private String value;

    public static TokenResponseDto from(Token token){
        TokenResponseDto responseDto = new TokenResponseDto();
        responseDto.setValue(token.getValue());
        return responseDto;
    }
}
