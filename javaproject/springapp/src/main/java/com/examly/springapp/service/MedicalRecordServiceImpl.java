package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;
@Service
public class MedicalRecordServiceImpl implements MedicalRecordService{

    @Autowired
    private MedicalRecordRepository repo;

    @Override
    public MedicalRecord createMedicalRecord(MedicalRecord record){
        return repo.save(record);  
    }

    @Override
    public MedicalRecord getMedicalRecordById(Long id){
        return repo.findById(id).orElse(null);
    }

    @Override
    public MedicalRecord updateMedicalRecord(Long id,MedicalRecord record ){
        MedicalRecord existing = repo.findById(id).orElse(null);
        if(existing==null){
            return null;
        }
        existing.setDiagnosis(record.getDiagnosis());
        existing.setPrescription(record.getPrescription());
        existing.setPatient(record.getPatient());

        return repo.save(existing);
    }

    @Override
    public List<MedicalRecord>getRecordsByPatientId(Long patientId){
        return repo.findByPatientId(patientId);
    }

}
