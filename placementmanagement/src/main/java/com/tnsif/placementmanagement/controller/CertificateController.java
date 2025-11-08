package com.tnsif.placementmanagement.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.tnsif.placementmanagement.entity.Certificate;
import com.tnsif.placementmanagement.service.CertificateService;

import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/certificate")
public class CertificateController {

    @Autowired
    private CertificateService service;

    // ✅ Get all certificates
    @GetMapping
    public List<Certificate> list() {
        return service.listAll();
    }

    // ✅ Add a new certificate
    @PostMapping
    public ResponseEntity<Certificate> add(@RequestBody Certificate certificate) {
        try {
            service.save(certificate);
            return new ResponseEntity<>(certificate, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // ✅ Get a certificate by ID
    @GetMapping("/{id}")
    public ResponseEntity<Certificate> get(@PathVariable Integer id) {
        try {
            Certificate certificate = service.get(id);
            return new ResponseEntity<>(certificate, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // ✅ Delete a certificate
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        try {
            service.delete(id);
            return new ResponseEntity<>("Certificate deleted successfully", HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>("Certificate not found", HttpStatus.NOT_FOUND);
        }
    }

    // ✅ Update an existing certificate
    @PutMapping("/{id}")
    public ResponseEntity<Certificate> update(@PathVariable Integer id, @RequestBody Certificate updateCert) {
        try {
            Certificate exist = service.get(id);
            exist.setStudentName(updateCert.getStudentName());
            exist.setCollegeName(updateCert.getCollegeName());
            exist.setCourse(updateCert.getCourse());
            exist.setYearOfPassing(updateCert.getYearOfPassing());
            exist.setGrade(updateCert.getGrade());
            exist.setCertificateNumber(updateCert.getCertificateNumber());
            
            service.update(exist);
            return new ResponseEntity<>(exist, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
