//package com.example.OAuth20.controller;
//
//
////import com.example.OAuth20.entities.Division;
//import com.example.OAuth20.service.DivisionService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/divisions")
//public class DivisionController {
//
//    private final DivisionService divisionService;
//
//    public DivisionController(DivisionService divisionService) {
//        this.divisionService = divisionService;
//    }
//
//    // GET all divisions
//    @GetMapping
//    public ResponseEntity<List<Division>> getAllDivisions() {
//        return ResponseEntity.ok(divisionService.getAllDivisions());
//    }
//
//    // POST new division
//    @PostMapping
//    public ResponseEntity<Division> createDivision(@RequestBody Division division) {
//        return ResponseEntity.ok(divisionService.createDivision(division));
//    }
//}
