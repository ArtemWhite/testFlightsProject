package org.example.validator;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.example.dto.CreateUserDto;
import org.example.entity.Gender;
import org.example.entity.Role;
import org.example.utils.LocalDateFormatter;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CreateUserValidator implements Validator<CreateUserDto>
{
    private static final CreateUserValidator INSTANCE = new CreateUserValidator();


    public ValidationResult isValid(CreateUserDto userDto)
    {
        var validationResult = new ValidationResult();
        if (!LocalDateFormatter.isValid(userDto.getBirthday()))
        {
            validationResult.add(Error.of("invalid.birthday", "Birthday isn't correct"));
        }

        if (Gender.find(userDto.getGender()).isEmpty())
        {
            validationResult.add(Error.of("invalid.gender", "Gender isn't correct"));
        }

        if (Role.find(userDto.getRole()).isEmpty())
        {
            validationResult.add(Error.of("invalid.role", "Role isn't correct"));
        }

        return validationResult;
    }

    public static CreateUserValidator getInstance()
    {
        return INSTANCE;
    }
}
