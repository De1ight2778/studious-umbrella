package com.md.basePlatform.repository;

import com.md.basePlatform.domain.DroneType;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface DroneTypeMapper {
    int insert(DroneType droneType);
    int update(DroneType droneType);
    int delete(Long id);
    DroneType selectById(Long id);
    List<DroneType> selectAll();
    DroneType selectByName(String name);
}
