package com.clinic.clinic_appointment.service;

import com.clinic.clinic_appointment.model.DoctorSlot;
import com.clinic.clinic_appointment.repository.DoctorSlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorSlotService {

    private final DoctorSlotRepository repo;

    public DoctorSlotService(DoctorSlotRepository repo) {
        this.repo = repo;
    }

    public DoctorSlot createSlot(DoctorSlot slot) {
        slot.setStatus("AVAILABLE");
        return repo.save(slot);
    }

    public List<DoctorSlot> getAvailableSlots() {
        return repo.findByStatus("AVAILABLE");
    }

    public List<DoctorSlot> filterByDoctor(String doctorName) {
        return repo.findByDoctorName(doctorName);
    }

    public List<DoctorSlot> filterBySpecialization(String sp) {
        return repo.findBySpecialization(sp);
    }

    public DoctorSlot getSlot(Long id) {
        return repo.findById(id).orElse(null);
    }

    public DoctorSlot save(DoctorSlot slot) {
        return repo.save(slot);
    }

    public List<DoctorSlot> listAll() { return repo.findAll();}

    public void delete(Long id) { repo.deleteById(id); }
}
