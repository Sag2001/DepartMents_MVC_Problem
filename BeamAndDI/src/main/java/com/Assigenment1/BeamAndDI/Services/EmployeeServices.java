package com.Assigenment1.BeamAndDI.Services;

import com.Assigenment1.BeamAndDI.DTO.EmployeeDTO;
import com.Assigenment1.BeamAndDI.Entity.EmployeeEntity;
import com.Assigenment1.BeamAndDI.Repositories.Repositories;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServices {
    private final Repositories repositories;
    private final ModelMapper modelMapper;
    public EmployeeServices(Repositories repositories, ModelMapper modelMapper) {
        this.repositories = repositories;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDTO> getEmp(Long ID) {
        Optional<EmployeeEntity> employeeEntity =  repositories.findById(ID);
        return employeeEntity.map(employeeEntity1 -> modelMapper.map(employeeEntity1,EmployeeDTO.class));
    }

    public EmployeeDTO createEmp(EmployeeDTO employeeDTO) {
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO,EmployeeEntity.class);
        EmployeeEntity saveEmp = repositories.save(employeeEntity);
        return modelMapper.map(saveEmp,EmployeeDTO.class);
    }

    public EmployeeDTO updateEmp(EmployeeDTO updateEmp, Long id) {
        EmployeeEntity employeeEntity = modelMapper.map(updateEmp,EmployeeEntity.class);
        employeeEntity.setId(id);
        EmployeeEntity updatedEmp = repositories.save(employeeEntity);
        return modelMapper.map(updatedEmp,EmployeeDTO.class);
    }

    public List<EmployeeDTO> printEmp() {
        List<EmployeeEntity> employeeEntities = repositories.findAll();
        return employeeEntities
                .stream()
                .map(employeeEntities1 -> modelMapper.map(employeeEntities1,EmployeeDTO.class))
                .toList();
    }

    public boolean deleteEmp(Long id) {
        boolean exists = repositories.existsById(id);
        if(!exists) return false;
        repositories.deleteById(id);
        return true;
    }
}
