package com.ehealth.backend.controller;

import com.ehealth.backend.model.Appointment;
import com.ehealth.backend.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        return service.bookAppointment(appointment);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return service.getAllAppointments();
    }

    @GetMapping("/{id}")
    public Appointment getAppointment(@PathVariable String id) {
        return service.getAppointment(id);
    }

    @DeleteMapping("/{id}")
    public String cancelAppointment(@PathVariable String id) {
        service.cancelAppointment(id);
        return "Appointment cancelled successfully!";
    }
}
