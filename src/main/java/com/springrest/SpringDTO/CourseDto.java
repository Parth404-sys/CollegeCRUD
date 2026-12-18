package com.springrest.SpringDTO;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseDto {
    private int id;
    private String title;
    private String description;


}
