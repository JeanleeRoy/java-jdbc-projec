package org.example.model;

public record Employee(
        Integer id,
        String first_name,
        String pa_surname,
        String ma_surname,
        String email,
        Float salary) {
}
