package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    private PatientRepository repo;

    @Override
    public Patient createPatient(Patient patient){
        return repo.save(patient);
    }

    @Override
    public Patient getPatientById(Long id){
        return repo.findById(id).orElse(null);
    }

    @Override
    public Patient updatePatient(Long id,Patient patient ){
        Patient existing = repo.findById(id).orElse(null);
        if(existing==null) return null;

        existing.setName(patient.getName());
        existing.setEmail(patient.getEmail());
        existing.setPhone(patient.getPhone());
        existing.setAddress(patient.getAddress());
        existing.setAge(patient.getAge());

        return repo.save(existing);
    }

    

    
}
