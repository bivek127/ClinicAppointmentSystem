package com.clinic.clinic_appointment.controller;

import com.clinic.clinic_appointment.model.DoctorSlot;
import com.clinic.clinic_appointment.service.AppointmentService;
import com.clinic.clinic_appointment.service.DoctorSlotService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PatientController {

    private final DoctorSlotService slotService;
    private final AppointmentService appointmentService;

    public PatientController(DoctorSlotService slotService, AppointmentService appointmentService) {
        this.slotService = slotService;
        this.appointmentService = appointmentService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("slots", slotService.getAvailableSlots());
        return "availableSlots";
    }

    @PostMapping("/book")
    public String bookAppointment(@RequestParam String name,
                                  @RequestParam String email,
                                  @RequestParam Long slotId) {
        appointmentService.bookAppointment(name, email, slotId);
        return "redirect:/history?email=" + email;
    }

    @GetMapping("/history")
    public String history(@RequestParam String email, Model model) {
        model.addAttribute("appointments", appointmentService.getHistory(email));
        return "history";
    }

    @PostMapping("/filterDoctor")
    public String filterDoctor(@RequestParam String doctorName, Model model) {
        model.addAttribute("slots", slotService.filterByDoctor(doctorName));
        return "availableSlots";
    }

    @PostMapping("/filterSp")
    public String filterSp(@RequestParam String specialization, Model model) {
        model.addAttribute("slots", slotService.filterBySpecialization(specialization));
        return "availableSlots";
    }
}
