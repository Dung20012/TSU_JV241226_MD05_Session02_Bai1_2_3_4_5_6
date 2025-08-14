package com.ra.Session_02.model;

import com.ra.Session_02.validation.UniqueTitle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
public class MovieDTO {
    @NotBlank
    @UniqueTitle
    private String title;

    @NotBlank
    private String director;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate releaseDate;

    @NotNull
    private Double rating;
}
