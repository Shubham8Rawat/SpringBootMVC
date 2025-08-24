package com.codeWith.Shubham.springMaven.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data//now as they are private , we need a getter , setter and a Constructor
//to avoid these many lines of code we use lombok
@AllArgsConstructor
@NoArgsConstructor//these all made by lombok
public class EmployeeDTO {

    private Long id;
    private String name;
    private LocalDate dateOfJoining;
    @JsonProperty("isActive")
    private boolean isActive;
    //when serialization and deserialization happen in jaxon and json , isActive gets Active.


}
// Between presentation and service layer