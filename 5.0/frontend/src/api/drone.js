import request from './request'

// 分页查询无人机列表，params 含 keyword、status、pageNum、pageSize
export function fetchDrones(params) {
  return request.get('/drones', { params })
}

// 根据 ID 查询单条
export function getDrone(id) {
  return request.get(`/drones/${id}`)
}

// 新增
export function createDrone(data) {
  return request.post('/drones', data)
}

// 更新
export function updateDrone(id, data) {
  return request.put(`/drones/${id}`, data)
}

// 删除
export function deleteDrone(id) {
  return request.delete(`/drones/${id}`)
}

// AI 生成属性（不保存，仅返回生成的字段）
export function aiGenerate(data) {
  return request.post('/drones/ai-generate', data)
}
