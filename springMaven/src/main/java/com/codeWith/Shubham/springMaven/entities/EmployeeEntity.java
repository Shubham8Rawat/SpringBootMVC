package com.codeWith.Shubham.springMaven.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Data//now as they are private , we need a getter , setter and a Constructor
//to avoid these many lines of code we use lombok
@AllArgsConstructor
@NoArgsConstructor//these all made by lombok

public class EmployeeEntity {

    //whenever we create a table we need to determine that something like this is a primary key
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private LocalDate dateOfJoining;
    private boolean isActive;
}
// between service layer and database layer
//this entity is like our database, and we need to do operation over this data in the database