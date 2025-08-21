//package com.example.OAuth20.service;
//
//
//import com.example.OAuth20.entities.Division;
//import com.example.OAuth20.repository.DivisionRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class DivisionService {
//
//    private final DivisionRepository divisionRepository;
//
//    public DivisionService(DivisionRepository divisionRepository) {
//        this.divisionRepository = divisionRepository;
//    }
//
//    public List<Division> getAllDivisions() {
//        return divisionRepository.findAll();
//    }
//
//    public Division createDivision(Division division) {
//        return divisionRepository.save(division);
//    }
//}
