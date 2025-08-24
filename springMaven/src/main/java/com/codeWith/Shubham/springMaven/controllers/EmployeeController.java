package com.codeWith.Shubham.springMaven.controllers;

//Operations
//GET /employees
//POST /employees
//DELETE /employee/{id}

import com.codeWith.Shubham.springMaven.dto.EmployeeDTO;
import com.codeWith.Shubham.springMaven.entities.EmployeeEntity;
import com.codeWith.Shubham.springMaven.repositories.EmployeeRepository;
import com.codeWith.Shubham.springMaven.services.EmployeeService;
import jakarta.websocket.server.PathParam;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController //marks this as a controller (REST particularly _acc to rest API data should be in json )
@RequestMapping(path = "/employees") //to avoid repeating the same route
public class EmployeeController {

    private final EmployeeService employeeService;




    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @GetMapping(path="/{id}")//ID is required in the URL!!
    //@GetMapping(path="/employees")
    //public EmployeeDTO getEmployee(@PathVariable("id") Long employeeId){
    //return new EmployeeDTO(employeeId, "Shubh", LocalDate.of(2024, 1, 2), true);

    public EmployeeDTO getEmployeeById(@PathVariable("id") Long employeeId){
        return employeeService.getEmployeeById(employeeId);
    }


    /*@GetMapping(path="/employees")
    public String getData(@PathParam("sortBy") String sortBy)
    //public String getData(@PathParam("sortBy") String sortBy,Integer Limit)
    {
        return "Hello " +sortBy;
        //"Hello " +sortBy +" "+ limit
        //localhost:8080/employees?sortBy=color&limit=10
    }*/

    //@PostMapping(path="/employees") // as path is done in @RequestMapping
    @PostMapping
    //using request object
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO employeeDTO){
        return employeeService.createNewEmployee(employeeDTO);

    }

}
//local host or 120.0.0.1 like this local IP both are same .
