package com.example.AccountService.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Data
@Schema(name = "User", description = "Schema to hold the details of users")
public class UserDto {
    @Schema(name = "user id ",description = "Holds the user id ")
    private Integer userId;

    @Schema(name = "user name ",description = "Holds the user name ")
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(name = "user email ",description = "Holds the user email ")
    @Email(message = "Invalid email")
    @NotBlank
    @NotEmpty(message = "email can't be empty ")
    private String email;

    @Schema(name = "user password ",description = "Holds the user password ")
    @Size(min = 6, message = "Password must be at least 6 characters")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "Password must be at least 8 characters and include uppercase, lowercase, number and special character"
    )
    private String password;
}

