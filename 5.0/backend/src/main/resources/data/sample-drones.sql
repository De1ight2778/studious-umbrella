-- 示例无人机数据（SQLite），共 5 条
INSERT INTO drone_info (name, serial_number, model, manufacturer, max_flight_time, max_range_km, max_altitude_m, weight_kg, camera_spec, battery_type, status, ai_generated, remark, create_time, update_time) VALUES
('电力巡检无人机-A1', 'SN-EP2024001', 'M300-RTK', '大疆创新', 55, 12.50, 500, 1.75, '4K/60fps 1英寸 CMOS', '智能飞行电池 LiPo 4S', 'ACTIVE', 1, '用于输电线路日常巡检', datetime('now'), datetime('now')),
('农业植保机-B2', 'SN-AG2024002', 'T40', '极飞科技', 32, 8.20, 300, 2.10, '4800万像素航拍相机', '模块化快换电池', 'ACTIVE', 1, '大田作物喷洒作业', datetime('now'), datetime('now')),
('航拍测绘机-C3', 'SN-SV2024003', 'P4-RTK', '大疆创新', 45, 15.00, 600, 1.50, '三轴机械增稳云台', '高能量密度锂聚合物', 'ACTIVE', 1, '三维建模与地形测绘', datetime('now'), datetime('now')),
('应急救援机-D4', 'SN-ER2024004', 'E520', '纵横股份', 68, 20.00, 800, 2.80, '红外+可见光双光', '氢燃料电池（实验型）', 'ACTIVE', 0, '灾害现场侦察与物资投送', datetime('now'), datetime('now')),
('消费娱乐机-E5', 'SN-CF2024005', 'Mini 3 Pro', '大疆创新', 28, 5.50, 120, 0.25, '1080P/120fps', '智能飞行电池 LiPo 4S', 'ACTIVE', 0, '个人航拍与旅行记录', datetime('now'), datetime('now'));
