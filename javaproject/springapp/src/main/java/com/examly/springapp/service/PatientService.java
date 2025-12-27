package com.examly.springapp.service;
import com.examly.springapp.model.Patient;

public interface PatientService {

    Patient createPatient(Patient patient);
    Patient getPatientById(Long id);
    Patient updatePatient(Long id,Patient patient);
}