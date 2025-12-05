package org.cristian.about.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class AboutDTO {
    private Integer id;
    private String bio;
    private Double totalYearsOfExp;
    private String employer;
    private boolean employed;
    private String location;
}
