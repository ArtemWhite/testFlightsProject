package org.example.dto;

import lombok.Builder;
import lombok.Value;

@Value  //Сгенерирует final по всем поялм и конструктор к ним, не подразумевает изменение
@Builder
public class CreateUserDto
{
    String name;
    String birthday;
    String email;
    String password;
    String role;
    String gender;
}
