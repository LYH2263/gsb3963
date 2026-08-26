<template>
  <div class="main-layout">
    <header class="navbar glass-card">
      <div class="logo">
        <el-icon><Fold /></el-icon>
        <span>通信录管理系统</span>
      </div>
      <div class="user-info">
        <span>欢迎, {{ username }}</span>
        <el-divider direction="vertical" />
        <el-button type="danger" link @click="handleLogout">
          <el-icon><SwitchButton /></el-icon>退出登录
        </el-button>
      </div>
    </header>

    <main class="content-area">
      <div class="search-section glass-card">
        <el-form :inline="true" :model="searchForm" class="demo-form-inline">
          <el-form-item label="姓名">
            <el-input v-model="searchForm.name" placeholder="精确姓名" clearable />
          </el-form-item>
          <el-form-item label="电话">
            <el-input v-model="searchForm.phone" placeholder="精确电话" clearable />
          </el-form-item>
          <el-form-item label="地址">
            <el-input v-model="searchForm.address" placeholder="模糊地址" clearable />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="fetchData">查询</el-button>
            <el-button @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>
      </div>

      <div class="table-section glass-card">
        <div class="table-header">
          <h3>联系人列表</h3>
          <el-button type="success" @click="handleAdd">
            <el-icon><Plus /></el-icon>新增联系人
          </el-button>
        </div>
        <el-table :data="tableData" v-loading="loading" style="width: 100%">
          <el-table-column prop="name" label="姓名" width="120" />
          <el-table-column prop="gender" label="性别" width="80" />
          <el-table-column prop="phone" label="电话" width="150" />
          <el-table-column prop="address" label="地址" show-overflow-tooltip />
          <el-table-column prop="zipCode" label="邮编" width="100" />
          <el-table-column label="操作" width="200" fixed="right">
            <template #default="scope">
              <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
              <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </main>

    <!-- Add/Edit Dialog -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="500px"
      class="custom-dialog"
    >
      <el-form :model="staffForm" :rules="rules" ref="staffRef" label-width="80px">
        <el-form-item label="姓名" prop="name">
          <el-input v-model="staffForm.name" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="staffForm.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="staffForm.phone" />
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="staffForm.address" type="textarea" />
        </el-form-item>
        <el-form-item label="邮编" prop="zipCode">
          <el-input v-model="staffForm.zipCode" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../api/request'

const router = useRouter()
const username = ref('')
const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const tableData = ref([])
const staffRef = ref()

const searchForm = reactive({
  name: '',
  phone: '',
  address: ''
})

const staffForm = reactive({
  id: null,
  name: '',
  gender: '男',
  phone: '',
  address: '',
  zipCode: ''
})

const rules = {
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }],
  phone: [
    { required: true, message: '请输入电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$|^0\d{2,3}-?\d{7,8}$/, message: '请输入正确的电话号码格式', trigger: 'blur' }
  ],
  address: [{ required: true, message: '请输入地址', trigger: 'blur' }],
  zipCode: [
    { required: true, message: '请输入邮编', trigger: 'blur' },
    { pattern: /^\d{6}$/, message: '请输入正确的6位邮政编码', trigger: 'blur' }
  ]
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await request.get('/staff/list', { params: searchForm })
    tableData.value = res.data
  } finally {
    loading.value = false
  }
}

const resetSearch = () => {
  searchForm.name = ''
  searchForm.phone = ''
  searchForm.address = ''
  fetchData()
}

const handleAdd = () => {
  dialogTitle.value = '新增联系人'
  Object.assign(staffForm, {
    id: null,
    name: '',
    gender: '男',
    phone: '',
    address: '',
    zipCode: ''
  })
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  dialogTitle.value = '编辑联系人'
  Object.assign(staffForm, row)
  dialogVisible.value = true
}

const handleDelete = (row: any) => {
  ElMessageBox.confirm(`确定要删除联系人 ${row.name} 吗？`, '警告', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    await request.delete(`/staff/${row.id}`)
    ElMessage.success('删除成功')
    fetchData()
  })
}

const handleSubmit = async () => {
  if (!staffRef.value) return
  await staffRef.value.validate(async (valid: boolean) => {
    if (valid) {
      submitLoading.value = true
      try {
        await request.post('/staff/save', staffForm)
        ElMessage.success('保存成功')
        dialogVisible.value = false
        fetchData()
      } finally {
        submitLoading.value = false
      }
    }
  })
}

const handleLogout = () => {
  localStorage.removeItem('user')
  router.push('/login')
}

onMounted(() => {
  const user = JSON.parse(localStorage.getItem('user') || '{}')
  username.value = user.username
  fetchData()
})
</script>

<style scoped>
.main-layout {
  padding: 24px;
  max-width: 1200px;
  margin: 0 auto;
}

.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 24px;
  height: 64px;
  margin-bottom: 24px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 1.2rem;
  font-weight: bold;
  color: var(--primary-color);
}

.search-section {
  padding: 20px;
  margin-bottom: 24px;
}

.table-section {
  padding: 24px;
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.table-header h3 {
  margin: 0;
  color: #303133;
}

.custom-dialog :deep(.el-dialog) {
  border-radius: 16px;
  overflow: hidden;
}
</style>
