package org.cristian.about.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class AboutDTO {
    int id;
    String bio;
    Double yearsOfExp;
    String employmentStatus;
    String location;
}
