package com.wakeup.wakeup.forms;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserForm {

    @NotBlank(message = "Name can't be blank")
    private String name;

    @NotBlank(message = "Phone Number can't be blank")
    private String phoneNumber;

    @NotBlank(message = "message can't be blank")
    private String message;

    @NotBlank(message = "keyword can't be empty")
    private String keyword;

    @NotBlank(message = "frequency can't be blank")
    private String frequency;

}
