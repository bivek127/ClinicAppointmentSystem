package com.clinic.clinic_appointment.repository;

import com.clinic.clinic_appointment.model.DoctorSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DoctorSlotRepository extends JpaRepository<DoctorSlot, Long> {

    List<DoctorSlot> findByStatus(String status);
    List<DoctorSlot> findByDoctorName(String doctorName);
    List<DoctorSlot> findBySpecialization(String specialization);

}
