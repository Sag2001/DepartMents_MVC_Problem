package com.Assigenment1.BeamAndDI.Controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.Assigenment1.BeamAndDI.DTO.EmployeeDTO;
import com.Assigenment1.BeamAndDI.Services.EmployeeServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping (path = "/departments")
public class EmployeeSalary {
    private final EmployeeServices employeeServices;

    public EmployeeSalary(EmployeeServices employeeServices) {
        this.employeeServices = employeeServices;
    }
    // Get Employee By ID
    @GetMapping (path = "/{id}")
    public ResponseEntity<EmployeeDTO> getEmp(@PathVariable Long id){
        Optional<EmployeeDTO> employeeDTO = employeeServices.getEmp(id);
        return employeeDTO.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    // Get all Employee
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> printEmp(@RequestParam (required = false)Integer age,
                                      @RequestParam (required = false)String name){
        return ResponseEntity.ok(employeeServices.printEmp());
    }
    //Create New Employee
   @PostMapping
    public ResponseEntity<EmployeeDTO> createEmp(@RequestBody EmployeeDTO empId) {
        EmployeeDTO employeeDTO = employeeServices.createEmp(empId);
        return new ResponseEntity<>(employeeDTO, HttpStatus.CREATED);
    }
    //Update Employee
    @PutMapping(path = "/{id}")
    public ResponseEntity<EmployeeDTO> updateEmp(@RequestBody EmployeeDTO updateEmp , Long id){

        return ResponseEntity.ok(employeeServices.updateEmp(updateEmp,id));
    }
    //Delete Employee
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Boolean> deleteEmp(@PathVariable Long id){
        boolean gotExsits = employeeServices.deleteEmp(id);
        if(gotExsits) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

}
