package com.md.basePlatform.service.impl;

import com.md.basePlatform.domain.DroneType;
import com.md.basePlatform.repository.DroneTypeMapper;
import com.md.basePlatform.service.DroneTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DroneTypeServiceImpl implements DroneTypeService {

    @Autowired
    private DroneTypeMapper droneTypeMapper;

    @Override
    public int addDroneType(DroneType droneType) {
        return droneTypeMapper.insert(droneType);
    }

    @Override
    public int updateDroneType(DroneType droneType) {
        return droneTypeMapper.update(droneType);
    }

    @Override
    public int deleteDroneType(Long id) {
        return droneTypeMapper.delete(id);
    }

    @Override
    public DroneType getDroneTypeById(Long id) {
        return droneTypeMapper.selectById(id);
    }

    @Override
    public List<DroneType> getAllDroneTypes() {
        return droneTypeMapper.selectAll();
    }

    @Override
    public DroneType getDroneTypeByName(String name) {
        return droneTypeMapper.selectByName(name);
    }
}
