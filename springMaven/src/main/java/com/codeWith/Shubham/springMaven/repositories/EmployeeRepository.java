package com.codeWith.Shubham.springMaven.repositories;

import com.codeWith.Shubham.springMaven.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {

    //@Query("") for adv query ..
}
//when there was no SpringBoot , we used to write sql queries, but now with JPA (Java Persistence API), this automatically do the query.
//but we do have to support to write complex queries if needed , so for this we will extend JPA Repository and it itself extends all
// the needed repositories like CRUD Repository and the interface , ListCRUD Repository.or HQL for more complex automated queries.
