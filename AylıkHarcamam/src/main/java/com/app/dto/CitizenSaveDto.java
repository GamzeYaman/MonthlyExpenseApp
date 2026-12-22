package com.app.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CitizenSaveDto {
    private String citizenName;
    private String citizenSurname;
    private String username;
    @Size(min = 8, message = "Şifre en az sekiz karakterli olmalıdır.")
    private String password;
}
