package com.md.basePlatform.controller;

import com.md.basePlatform.domain.DroneType;
import com.md.basePlatform.service.DroneTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/droneType")
public class DroneTypeController {

    @Autowired
    private DroneTypeService droneTypeService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("droneTypes", droneTypeService.getAllDroneTypes());
        return "droneType/index";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("droneType", new DroneType());
        return "droneType/add";
    }

    @PostMapping("/add")
    public String addDroneType(DroneType droneType) {
        droneTypeService.addDroneType(droneType);
        return "redirect:/droneType/";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        DroneType droneType = droneTypeService.getDroneTypeById(id);
        model.addAttribute("droneType", droneType);
        return "droneType/edit";
    }

    @PostMapping("/edit")
    public String editDroneType(DroneType droneType) {
        droneTypeService.updateDroneType(droneType);
        return "redirect:/droneType/";
    }

    @GetMapping("/delete/{id}")
    public String deleteDroneType(@PathVariable Long id) {
        droneTypeService.deleteDroneType(id);
        return "redirect:/droneType/";
    }
}
