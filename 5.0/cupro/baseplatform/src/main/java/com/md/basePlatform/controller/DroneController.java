package com.md.basePlatform.controller;

import com.md.basePlatform.domain.Drone;
import com.md.basePlatform.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/drone")
public class DroneController {

    @Autowired
    private DroneService droneService;

    // 首页，显示所有无人机列表
    @GetMapping("/")
    public String index(Model model) {
        List<Drone> drones = droneService.getAllDrones();
        model.addAttribute("drones", drones);
        return "drone/index";
    }

    // 跳转到添加无人机页面
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("drone", new Drone());
        return "drone/add";
    }

    // 执行添加无人机操作
    @PostMapping("/add")
    public String addDrone(Drone drone) {
        droneService.addDrone(drone);
        return "redirect:/drone/";
    }

    // 跳转到编辑无人机页面
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Drone drone = droneService.getDroneById(id);
        model.addAttribute("drone", drone);
        return "drone/edit";
    }

    // 执行编辑无人机操作
    @PostMapping("/edit")
    public String editDrone(Drone drone) {
        droneService.updateDrone(drone);
        return "redirect:/drone/";
    }

    // 删除无人机
    @GetMapping("/delete/{id}")
    public String deleteDrone(@PathVariable Long id) {
        droneService.deleteDrone(id);
        return "redirect:/drone/";
    }

    // 查看无人机详情
    @GetMapping("/detail/{id}")
    public String detailPage(@PathVariable Long id, Model model) {
        Drone drone = droneService.getDroneById(id);
        model.addAttribute("drone", drone);
        return "drone/detail";
    }

    // 搜索无人机
    @PostMapping("/search")
    public String searchDrones(@RequestParam String keyword, Model model) {
        Map<String, Object> condition = new HashMap<>();
        condition.put("name", keyword);
        condition.put("model", keyword);
        condition.put("manufacturer", keyword);
        List<Drone> drones = droneService.getDronesByCondition(condition);
        model.addAttribute("drones", drones);
        model.addAttribute("keyword", keyword);
        return "drone/index";
    }
}
