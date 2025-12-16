package com.example.presentationLayer.services;


import com.example.presentationLayer.dto.EmployeeDTO;
import com.example.presentationLayer.entities.EmployeeEntity;
import com.example.presentationLayer.repositories.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class EmployeeService {


    private final EmployeeRepo empRepo;
    private  final ModelMapper mapper;

    public EmployeeService(EmployeeRepo empRepo,ModelMapper mapper){
        this.empRepo=empRepo;
        this.mapper=mapper;
    }

    public EmployeeDTO updateEmployee(EmployeeDTO empDTO, Long empId) {
        EmployeeEntity entity=mapper.map(empDTO,EmployeeEntity.class);
        entity.setId(empId);
        EmployeeEntity savedEntity=empRepo.save(entity);
        return mapper.map(savedEntity,EmployeeDTO.class);
    }

    public EmployeeDTO findById(Long empID) {
        EmployeeEntity entity=empRepo.findById(empID).orElse(null);
        return mapper.map(entity,EmployeeDTO.class);
    }

    public EmployeeDTO save(EmployeeDTO emp) {
        EmployeeEntity ent=mapper.map(emp,EmployeeEntity.class);
        EmployeeEntity entity=empRepo.save(ent);
        return mapper.map(entity,EmployeeDTO.class);
    }

    public List<EmployeeDTO> findAll() {
        List<EmployeeEntity> entity=empRepo.findAll();
        return entity.stream().map(employeeEntity -> mapper.map(employeeEntity,EmployeeDTO.class)).
                collect(Collectors.toList());
    }

    public EmployeeDTO deleteEmployee(Long empId) {
        EmployeeEntity entity=empRepo.findById(empId).orElse(null);
        EmployeeDTO dto=mapper.map(entity,EmployeeDTO.class);
        empRepo.deleteById(empId);
        return dto;

    }


    public EmployeeDTO updatePartialEmployee(Long empId, Map<String, Object> map) {
        EmployeeEntity entity=empRepo.findById(empId).orElse(null);
        EmployeeEntity finalEntity = entity;
        map.forEach((key, value)->{
            Field fieldToUpdate= ReflectionUtils.findField(EmployeeEntity.class,key);
            fieldToUpdate.setAccessible(true);
            ReflectionUtils.setField(fieldToUpdate, finalEntity,value);
        });
        entity=empRepo.save(finalEntity);
        return mapper.map(entity,EmployeeDTO.class);

    }
}
