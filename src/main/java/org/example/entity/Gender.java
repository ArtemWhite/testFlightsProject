package org.example.entity;

import lombok.Getter;

import java.util.Arrays;
import java.util.Optional;

@Getter
public enum Gender
{
    MALE,
    FEMALE;

    public static Optional<Gender> find (String gender)
    {
        return Arrays.stream(values())
                .filter(it -> it.name().equals(gender))
                .findFirst();
    }
}
