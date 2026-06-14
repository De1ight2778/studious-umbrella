<!-- 无人机列表页：查询、表格、分页、新增/编辑弹窗 -->
<template>
  <div>
    <!-- 标题栏 + 新增按钮 -->
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h5 class="mb-0">无人机列表</h5>
      <button class="btn btn-primary" @click="openCreate">新增无人机</button>
    </div>

    <!-- 搜索条件区 -->
    <div class="card mb-3">
      <div class="card-body py-3">
        <div class="form-row">
          <div class="col-md-4">
            <input v-model="query.keyword" class="form-control" placeholder="名称/序列号/型号" @keyup.enter="loadData" />
          </div>
          <div class="col-md-3">
            <select v-model="query.status" class="form-control">
              <option value="">全部状态</option>
              <option value="ACTIVE">在用</option>
              <option value="MAINTENANCE">维护中</option>
              <option value="RETIRED">已退役</option>
            </select>
          </div>
          <div class="col-md-5">
            <button class="btn btn-secondary mr-2" @click="loadData">查询</button>
            <button class="btn btn-outline-secondary" @click="resetQuery">重置</button>
          </div>
        </div>
      </div>
    </div>

    <!-- 数据表格 -->
    <div class="card">
      <div class="table-responsive">
        <table class="table table-hover mb-0">
          <thead class="thead-light">
            <tr>
              <th>ID</th>
              <th>名称</th>
              <th>序列号</th>
              <th>型号</th>
              <th>厂商</th>
              <th>续航(min)</th>
              <th>航程(km)</th>
              <th>状态</th>
              <th>来源</th>
              <th width="160">操作</th>
            </tr>
          </thead>
          <tbody>
            <!-- 加载中占位行 -->
            <tr v-if="loading">
              <td colspan="10" class="text-center text-muted py-4">加载中...</td>
            </tr>
            <!-- 无数据 -->
            <tr v-else-if="list.length === 0">
              <td colspan="10" class="text-center text-muted py-4">暂无数据</td>
            </tr>
            <!-- v-for 遍历列表，:key 用 id 优化 DOM 更新 -->
            <tr v-for="item in list" :key="item.id">
              <td>{{ item.id }}</td>
              <td>{{ item.name }}</td>
              <td>{{ item.serialNumber }}</td>
              <td>{{ item.model }}</td>
              <td>{{ item.manufacturer }}</td>
              <td>{{ item.maxFlightTime }}</td>
              <td>{{ item.maxRangeKm }}</td>
              <td><span class="badge badge-info">{{ item.status }}</span></td>
              <td>
                <span v-if="item.aiGenerated === 1" class="badge badge-ai text-white">AI</span>
                <span v-else class="badge badge-secondary">手动</span>
              </td>
              <td>
                <button class="btn btn-sm btn-outline-primary mr-1" @click="openEdit(item)">编辑</button>
                <button class="btn btn-sm btn-outline-danger" @click="handleDelete(item)">删除</button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
      <!-- 分页 footer -->
      <div class="card-footer d-flex justify-content-between align-items-center">
        <span class="text-muted small">共 {{ total }} 条</span>
        <div>
          <button class="btn btn-sm btn-outline-secondary mr-2" :disabled="query.pageNum <= 1" @click="prevPage">上一页</button>
          <span class="small mr-2">第 {{ query.pageNum }} 页</span>
          <button class="btn btn-sm btn-outline-secondary" :disabled="query.pageNum * query.pageSize >= total" @click="nextPage">下一页</button>
        </div>
      </div>
    </div>

    <!-- 新增/编辑模态框：v-if 控制显示 -->
    <div v-if="showModal" class="modal fade show d-block" tabindex="-1" style="background: rgba(0,0,0,.5)">
      <div class="modal-dialog modal-lg">
        <div class="modal-content">
          <div class="modal-header">
            <h5 class="modal-title">{{ isEdit ? '编辑无人机' : '新增无人机' }}</h5>
            <button type="button" class="close" @click="closeModal"><span>&times;</span></button>
          </div>
          <div class="modal-body">
            <!-- 仅新增时显示 AI 生成区域 -->
            <div v-if="!isEdit" class="alert alert-info py-2">
              <div class="form-row align-items-end">
                <div class="col-md-5">
                  <label class="small mb-1">AI 生成：名称</label>
                  <input v-model="aiForm.name" class="form-control form-control-sm" placeholder="如：巡检无人机 A1" />
                </div>
                <div class="col-md-5">
                  <label class="small mb-1">用途（可选）</label>
                  <input v-model="aiForm.purpose" class="form-control form-control-sm" placeholder="如：电力巡检" />
                </div>
                <div class="col-md-2">
                  <button type="button" class="btn btn-sm btn-success btn-block" :disabled="aiLoading" @click="handleAiGenerate">
                    {{ aiLoading ? '...' : 'AI生成' }}
                  </button>
                </div>
              </div>
            </div>
            <form @submit.prevent="handleSubmit">
              <div class="form-row">
                <div class="form-group col-md-6">
                  <label>名称 *</label>
                  <input v-model="form.name" class="form-control" required />
                </div>
                <div class="form-group col-md-6">
                  <label>序列号 *</label>
                  <input v-model="form.serialNumber" class="form-control" required />
                </div>
                <div class="form-group col-md-4">
                  <label>型号</label>
                  <input v-model="form.model" class="form-control" />
                </div>
                <div class="form-group col-md-4">
                  <label>厂商</label>
                  <input v-model="form.manufacturer" class="form-control" />
                </div>
                <div class="form-group col-md-4">
                  <label>状态</label>
                  <select v-model="form.status" class="form-control">
                    <option value="ACTIVE">在用</option>
                    <option value="MAINTENANCE">维护中</option>
                    <option value="RETIRED">已退役</option>
                  </select>
                </div>
                <div class="form-group col-md-3">
                  <label>续航(分钟)</label>
                  <input v-model.number="form.maxFlightTime" type="number" class="form-control" />
                </div>
                <div class="form-group col-md-3">
                  <label>航程(km)</label>
                  <input v-model.number="form.maxRangeKm" type="number" step="0.01" class="form-control" />
                </div>
                <div class="form-group col-md-3">
                  <label>最大高度(m)</label>
                  <input v-model.number="form.maxAltitudeM" type="number" class="form-control" />
                </div>
                <div class="form-group col-md-3">
                  <label>重量(kg)</label>
                  <input v-model.number="form.weightKg" type="number" step="0.01" class="form-control" />
                </div>
                <div class="form-group col-md-6">
                  <label>相机规格</label>
                  <input v-model="form.cameraSpec" class="form-control" />
                </div>
                <div class="form-group col-md-6">
                  <label>电池类型</label>
                  <input v-model="form.batteryType" class="form-control" />
                </div>
                <div class="form-group col-12">
                  <label>备注</label>
                  <textarea v-model="form.remark" class="form-control" rows="2"></textarea>
                </div>
              </div>
              <div v-if="formError" class="alert alert-danger py-2">{{ formError }}</div>
              <div class="text-right">
                <button type="button" class="btn btn-secondary mr-2" @click="closeModal">取消</button>
                <button type="submit" class="btn btn-primary" :disabled="submitting">保存</button>
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { fetchDrones, createDrone, updateDrone, deleteDrone, aiGenerate } from '../api/drone'

const loading = ref(false)       // 列表加载中
const list = ref([])               // 当前页数据
const total = ref(0)               // 总记录数
const query = ref({ keyword: '', status: '', pageNum: 1, pageSize: 10 })  // 查询与分页参数

const showModal = ref(false)       // 是否显示弹窗
const isEdit = ref(false)          // true=编辑，false=新增
const submitting = ref(false)      // 保存中
const formError = ref('')          // 表单提交错误
const form = ref(emptyForm())      // 编辑表单数据
const aiForm = ref({ name: '', purpose: '' })  // AI 生成输入
const aiLoading = ref(false)       // AI 请求中

// 返回空表单对象，新增时复用
function emptyForm() {
  return {
    id: null,
    name: '',
    serialNumber: '',
    model: '',
    manufacturer: '',
    maxFlightTime: null,
    maxRangeKm: null,
    maxAltitudeM: null,
    weightKg: null,
    cameraSpec: '',
    batteryType: '',
    status: 'ACTIVE',
    aiGenerated: 0,
    remark: ''
  }
}

// 从后端拉取分页列表
async function loadData() {
  loading.value = true
  try {
    const res = await fetchDrones(query.value)
    list.value = res.data.list
    total.value = res.data.total
  } catch (e) {
    alert(e.message)
  } finally {
    loading.value = false
  }
}

// 重置查询条件并重新加载
function resetQuery() {
  query.value = { keyword: '', status: '', pageNum: 1, pageSize: 10 }
  loadData()
}

function prevPage() {
  if (query.value.pageNum > 1) {
    query.value.pageNum--
    loadData()
  }
}

function nextPage() {
  if (query.value.pageNum * query.value.pageSize < total.value) {
    query.value.pageNum++
    loadData()
  }
}

function openCreate() {
  isEdit.value = false
  form.value = emptyForm()
  aiForm.value = { name: '', purpose: '' }
  formError.value = ''
  showModal.value = true
}

function openEdit(item) {
  isEdit.value = true
  form.value = { ...item }  // 浅拷贝当前行数据到表单
  formError.value = ''
  showModal.value = true
}

function closeModal() {
  showModal.value = false
}

// 调用后端 AI 接口，将返回字段填入 form
async function handleAiGenerate() {
  if (!aiForm.value.name.trim()) {
    alert('请先输入无人机名称')
    return
  }
  aiLoading.value = true
  try {
    const res = await aiGenerate(aiForm.value)
    Object.assign(form.value, res.data)
    form.value.aiGenerated = 1
  } catch (e) {
    alert(e.message)
  } finally {
    aiLoading.value = false
  }
}

// 根据 isEdit 调用新增或更新接口
async function handleSubmit() {
  submitting.value = true
  formError.value = ''
  try {
    if (isEdit.value) {
      await updateDrone(form.value.id, form.value)
    } else {
      await createDrone(form.value)
    }
    closeModal()
    loadData()
  } catch (e) {
    formError.value = e.message
  } finally {
    submitting.value = false
  }
}

async function handleDelete(item) {
  if (!confirm(`确定删除「${item.name}」？`)) return
  try {
    await deleteDrone(item.id)
    loadData()
  } catch (e) {
    alert(e.message)
  }
}

// 组件挂载后自动加载第一页
onMounted(loadData)
</script>
