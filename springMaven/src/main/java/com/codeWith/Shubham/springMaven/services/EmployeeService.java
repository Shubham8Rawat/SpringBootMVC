package com.codeWith.Shubham.springMaven.services;

import com.codeWith.Shubham.springMaven.dto.EmployeeDTO;
import com.codeWith.Shubham.springMaven.entities.EmployeeEntity;
import com.codeWith.Shubham.springMaven.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class EmployeeService {

    //@Autowired
    final EmployeeRepository employeeRepository;
    final ModelMapper modelMapper;


    public EmployeeService(EmployeeRepository employeeRepository,
                           ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    /*public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository=employeeRepository;
    }*/
    //as now we are using model mapper we won't need this constructor


    public EmployeeDTO getEmployeeById(Long id) {
        //EmployeeRepository employeeEntity = employeeRepository.getById(id);
        //EmployeeRepository employeeEntity = employeeRepository.findById(id);
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(id);

        //return new EmployeeDTO(employeeEntity.getID(),employeeEntity.getName(),employeeEntity.getDateOfJoining(),employeeEntity.isActive());
        //we won't do the upper process again n again
        //this conversion to DTO into entity was very tidious , so there's a library known as model mapper for that :)
        //initialize final mapper at top or at the config
        return modelMapper.map(employeeEntity, EmployeeDTO.class);
    }

    //this could always be loosely coupled ..
    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO) {
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);
        return modelMapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);
    }

}