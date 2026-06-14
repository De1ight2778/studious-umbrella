-- 创建无人机类型表
CREATE TABLE IF NOT EXISTS drone_type (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建无人机表
CREATE TABLE IF NOT EXISTS drone (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(100) NOT NULL,
    model VARCHAR(100) NOT NULL,
    manufacturer VARCHAR(100) NOT NULL,
    flight_time INTEGER NOT NULL, -- 飞行时间（分钟）
    max_speed INTEGER NOT NULL, -- 最大速度（km/h）
    weight REAL NOT NULL, -- 重量（kg）
    payload REAL NOT NULL, -- 有效载荷（kg）
    status VARCHAR(20) NOT NULL, -- 状态：可用、维护中、故障
    ai_attributes TEXT, -- AI生成的属性（JSON格式）
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 插入测试数据
INSERT INTO drone (name, model, manufacturer, flight_time, max_speed, weight, payload, status, ai_attributes) VALUES
('无人机1', 'DJI Mavic Pro', '大疆', 30, 65, 0.734, 0.2, '可用', '{"battery_life": 28, "range": 7, "camera_quality": "4K", "stability": "优秀"}'),
('无人机2', 'Parrot Anafi', 'Parrot', 25, 55, 0.5, 0.15, '可用', '{"battery_life": 25, "range": 4, "camera_quality": "2.7K", "stability": "良好"}'),
('无人机3', 'Autel EVO II', 'Autel', 40, 70, 1.1, 0.3, '维护中', '{"battery_life": 38, "range": 9, "camera_quality": "8K", "stability": "优秀"}');