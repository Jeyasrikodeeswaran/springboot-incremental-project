package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository repo;

    @Override
    public Doctor createDoc(Doctor doctor) {
        return repo.save(doctor);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return repo.findAll(); 
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Doctor updateDoctor(Long id, Doctor doctor) {
        Doctor existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(doctor.getName());
        existing.setEmail(doctor.getEmail());
        existing.setPhone(doctor.getPhone());
        existing.setSpecialization(doctor.getSpecialization());
        existing.setRoomNumber(doctor.getRoomNumber());
        return repo.save(existing);
    }

    @Override
    public void deleteDoctor(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Page<Doctor>getDoctorsWithPagination(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return repo.findAll(pageable);
    }

}

