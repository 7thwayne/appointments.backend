package com.ehealth.backend.service;

import com.ehealth.backend.model.Appointment;
import com.ehealth.backend.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository repo;

    public AppointmentService(AppointmentRepository repo) {
        this.repo = repo;
    }

    // Book and save appointment
    public Appointment bookAppointment(Appointment appointment) {
        appointment.setStatus("BOOKED");
        return repo.save(appointment); // <-- this returns the saved object with ID
    }

    public List<Appointment> getAllAppointments() {
        return repo.findAll();
    }

    public Appointment getAppointment(String id) {
        return repo.findById(id).orElse(null);
    }

    public void cancelAppointment(String id) {
        Optional<Appointment> a = repo.findById(id);
        a.ifPresent(appointment -> {
            appointment.setStatus("CANCELLED");
            repo.save(appointment);
        });
    }
}