package com.example.blogsystemlab11.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name can not be empty")
    @Size(min = 4, message = "length must be at least 4 ")
    @Column(columnDefinition = "varchar(20) not null unique")
    private String userName;

    @NotEmpty(message = "password can not be empty")
    @Pattern(regexp = "^[A-Za-z0-9]+$", message = "password must contain upper letter lower letter and digit")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotEmpty(message = "email can not be empty")
    @Size(min = 4, message = "length must be at least 4 ")
    @Column(columnDefinition = "varchar(20) not null unique")
    private String email;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date")
    private LocalDate registrationDate;
}
