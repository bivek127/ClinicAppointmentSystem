package com.clinic.clinic_appointment.repository;

import com.clinic.clinic_appointment.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientEmail(String patientEmail);

}
