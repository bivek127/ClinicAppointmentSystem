package com.clinic.clinic_appointment.service;

import com.clinic.clinic_appointment.model.Appointment;
import com.clinic.clinic_appointment.model.DoctorSlot;
import com.clinic.clinic_appointment.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository repo;
    private final DoctorSlotService slotService;

    public AppointmentService(AppointmentRepository repo, DoctorSlotService slotService) {
        this.repo = repo;
        this.slotService = slotService;
    }

    public Appointment bookAppointment(String name, String email, Long slotId) {

        DoctorSlot slot = slotService.getSlot(slotId);

        if(slot == null) return null;
        if(!slot.getStatus().equals("AVAILABLE")) return null;

        slot.setStatus("BOOKED");
        slotService.save(slot);

        Appointment ap = new Appointment();
        ap.setPatientName(name);
        ap.setPatientEmail(email);
        ap.setSlot(slot);
        ap.setBookedTime(LocalDateTime.now().toString());

        return repo.save(ap);
    }

    public List<Appointment> getHistory(String email) {
        return repo.findByPatientEmail(email);
    }
}
