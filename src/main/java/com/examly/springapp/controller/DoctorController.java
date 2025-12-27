package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.repository.DoctorRepository;
import com.examly.springapp.model.Doctor;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    @Autowired
    private DoctorRepository repo;

    @GetMapping
    public ResponseEntity<List<Doctor>> getDoctor(){
        List<Doctor> allDoctors = repo.findAll();
        if(allDoctors.isEmpty()){
            return new ResponseEntity<> (HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(allDoctors,HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor){
        Doctor doc = repo.save(doctor);
        return new ResponseEntity<>(doc,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable int id,@RequestBody Doctor update){
        Doctor existing = repo.findById(id).orElse(null);
        if(existing==null){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        existing.setName(update.getName());
        existing.setEmail(update.getEmail());
        existing.setPhone(update.getPhone());
        existing.setSpecialization(update.getSpecialization());
        existing.setRoomNumber(update.getRoomNumber());
        Doctor newdoc = repo.save(existing);
        return new ResponseEntity<>(newdoc,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable int id){
        Doctor doct = repo.findById(id).orElse(null);
        if(doct == null){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(doct,HttpStatus.OK); 
    }
    
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Doctor>> getDoctorsPaginated(@PathVariable int pageNumber, @PathVariable int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Doctor> doctorPage = repo.findAll(pageable);
        return new ResponseEntity<>(doctorPage, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public boolean deleteDoctor(@PathVariable int id){
        return true;
    }
}
