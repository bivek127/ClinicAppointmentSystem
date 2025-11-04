package com.clinic.clinic_appointment.controller;

import com.clinic.clinic_appointment.model.DoctorSlot;
import com.clinic.clinic_appointment.service.DoctorSlotService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final DoctorSlotService slotService;

    public AdminController(DoctorSlotService slotService) {
        this.slotService = slotService;
    }

    @GetMapping("/slots")
    public String listSlots(Model model) {
        model.addAttribute("slots", slotService.listAll());
        model.addAttribute("slot", new DoctorSlot());
        return "adminSlots";
    }

    @PostMapping("/addSlot")
    public String addSlot(DoctorSlot slot) {
        slotService.createSlot(slot);
        return "redirect:/admin/slots";
    }

    @GetMapping("/delete/{id}")
    public String deleteSlot(@PathVariable Long id) {
        slotService.delete(id);
        return "redirect:/admin/slots";
    }
}
