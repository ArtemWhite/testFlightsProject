package org.example.mapper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.example.dto.UserDto;
import org.example.entity.Gender;
import org.example.entity.Role;
import org.example.entity.User;
import org.example.utils.LocalDateFormatter;

@NoArgsConstructor(access =  AccessLevel.PRIVATE)
public class UserMapper implements Mapper<UserDto, User>
{
    private static final UserMapper INSTANCE = new UserMapper();


    public static UserMapper getInstance()
    {
        return INSTANCE;
    }

    @Override
    public UserDto mapFrom(User user) {
        return  UserDto.builder()
                .name(user.getName())
                .birthday(user.getBirthday())
                .email(user.getEmail())
                .password(user.getPassword())
                .gender(user.getGender())
                .role(user.getRole())
                .build();
    }
}
