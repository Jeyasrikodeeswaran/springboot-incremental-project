package com.examly.springapp.service;

import com.examly.springapp.model.Appointment;

import java.util.*;
public interface AppointmentService {

    Appointment addAppointment(Appointment appointment);
    Appointment getAppointmentById(Long id);
    Appointment updateAppointment(Long id,Appointment appointment);
    List<Appointment>getAppointmentByStatus(String status);
}