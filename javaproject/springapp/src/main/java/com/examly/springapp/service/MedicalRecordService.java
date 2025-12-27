package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.MedicalRecord;

public interface MedicalRecordService {

    MedicalRecord createMedicalRecord(MedicalRecord record);
    MedicalRecord getMedicalRecordById(Long id);
    MedicalRecord updateMedicalRecord(Long id, MedicalRecord record);
    List<MedicalRecord>getRecordsByPatientId(Long patientId);
}