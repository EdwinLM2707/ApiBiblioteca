package com.biblioteca.api.biblioteca.Dtos;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibroDTO {
    private Long id;
    private String titulo;
    private Long autorId;
}

