package org.example._4springinit.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequestDto(
        @NotBlank(message = "Заполните имя.")
        String name,

        @NotBlank(message = "Заполните email.")
        @Email(message = "Некорректный формат email.")
        String email,

        @NotNull(message = "Заполните возраст.")
        @Min(value = 0, message = "Некорректный формат возраста.")
        Integer age
) {}