package com.Assigenment1.BeamAndDI.Repositories;

import com.Assigenment1.BeamAndDI.Entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repositories extends JpaRepository<EmployeeEntity,Long> {

}
