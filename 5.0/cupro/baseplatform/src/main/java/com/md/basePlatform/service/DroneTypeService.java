package com.md.basePlatform.service;

import com.md.basePlatform.domain.DroneType;
import java.util.List;

public interface DroneTypeService {
    int addDroneType(DroneType droneType);
    int updateDroneType(DroneType droneType);
    int deleteDroneType(Long id);
    DroneType getDroneTypeById(Long id);
    List<DroneType> getAllDroneTypes();
    DroneType getDroneTypeByName(String name);
}
