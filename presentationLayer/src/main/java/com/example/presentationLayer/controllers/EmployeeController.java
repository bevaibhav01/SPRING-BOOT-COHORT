package com.example.presentationLayer.controllers;


import com.example.presentationLayer.dto.EmployeeDTO;

import com.example.presentationLayer.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
public class EmployeeController {



    private final EmployeeService empService;

    public EmployeeController(EmployeeService empService){
        this.empService=empService;
    }

    @GetMapping(path="/")
    public String getMsg(){
        return "hello msg";
    }

    @GetMapping(path="/getEmp/{empID}")
    public EmployeeDTO getEmployee(@PathVariable Long empID){
        return empService.findById(empID);
    }


    @GetMapping("/employees")
    public int print(@RequestParam(required = false) int age){
        return age;
    }

    @PostMapping
    public EmployeeDTO createNewEmpy(@RequestBody @Valid EmployeeDTO emp){
        //emp.setId(100L);
        return empService.save(emp);

    }

    @GetMapping("/getAll")
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
        return ResponseEntity.ok(empService.findAll());
    }

    @PutMapping(path="/update/{empID}")
    public EmployeeDTO updateEmployee(@RequestBody EmployeeDTO empDTO, @PathVariable Long empID){
        return empService.updateEmployee(empDTO,empID);
    }

    @DeleteMapping("/delete/{empId}")
    public EmployeeDTO deleteEmployee(@PathVariable Long empId){
        return empService.deleteEmployee(empId);
    }

    @PatchMapping("/update/{empId}")
    public EmployeeDTO updatePartialEmployee(@PathVariable Long empId, @RequestBody Map<String, Object> map){
        return empService.updatePartialEmployee(empId, map);
    }

}
