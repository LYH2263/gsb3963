<template>
  <div class="login-container">
    <div class="login-box glass-card">
      <div class="login-left">
        <div class="brand">
          <h1>加入我们</h1>
          <p>开启便捷的通信管理新篇章</p>
        </div>
      </div>
      <div class="login-right">
        <div class="form-title">
          <h2>创建账号</h2>
          <p>请填写以下信息完成注册</p>
        </div>
        <el-form :model="regForm" :rules="rules" ref="regRef">
          <el-form-item prop="username">
            <el-input 
              v-model="regForm.username" 
              placeholder="设置用户名" 
              prefix-icon="User"
              size="large"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input 
              v-model="regForm.password" 
              type="password" 
              placeholder="设置密码" 
              prefix-icon="Lock"
              show-password
              size="large"
            />
          </el-form-item>
          <el-form-item prop="confirmPassword">
            <el-input 
              v-model="regForm.confirmPassword" 
              type="password" 
              placeholder="确认密码" 
              prefix-icon="CircleCheck"
              show-password
              size="large"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :loading="loading" @click="handleRegister" class="submit-btn" size="large">
              注 册
            </el-button>
          </el-form-item>
          <div class="register-link">
            已有账号？ <router-link to="/login">返回登录</router-link>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../api/request'

const router = useRouter()
const loading = ref(false)
const regRef = ref()

const regForm = reactive({
  username: '',
  password: '',
  confirmPassword: ''
})

const validatePass2 = (rule: any, value: any, callback: any) => {
  if (value !== regForm.password) {
    callback(new Error('两次输入密码不一致!'))
  } else {
    callback()
  }
}

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  confirmPassword: [
    { required: true, message: '请再次输入密码', trigger: 'blur' },
    { validator: validatePass2, trigger: 'blur' }
  ]
}

const handleRegister = async () => {
  if (!regRef.value) return
  await regRef.value.validate(async (valid: boolean) => {
    if (valid) {
      loading.value = true
      try {
        await request.post('/auth/register', {
          username: regForm.username,
          password: regForm.password
        })
        ElMessage.success('注册成功，请登录')
        router.push('/login')
      } catch (error) {
        console.error(error)
      } finally {
        loading.value = false
      }
    }
  })
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.login-box {
  width: 900px;
  max-width: 100%;
  height: 580px;
  display: flex;
  overflow: hidden;
}

.login-left {
  flex: 1;
  background: linear-gradient(rgba(103, 194, 58, 0.8), rgba(103, 194, 58, 0.9)), url('https://images.unsplash.com/photo-1517245386807-bb43f82c33c4?q=80&w=1000&auto=format&fit=crop') center/cover;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px;
  text-align: center;
}

.brand h1 {
  font-size: 3rem;
  margin-bottom: 20px;
  font-weight: 800;
  letter-spacing: 2px;
}

.brand p {
  font-size: 1.1rem;
  opacity: 0.9;
}

.login-right {
  flex: 1;
  padding: 50px 50px;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.form-title {
  margin-bottom: 30px;
}

.form-title h2 {
  font-size: 2rem;
  color: #303133;
  margin-bottom: 10px;
}

.form-title p {
  color: #909399;
}

.submit-btn {
  width: 100%;
  margin-top: 10px;
}

.register-link {
  text-align: center;
  margin-top: 20px;
  font-size: 0.9rem;
  color: #606266;
}

.register-link a {
  color: #67c23a;
  text-decoration: none;
  font-weight: 500;
}

@media (max-width: 768px) {
  .login-left {
    display: none;
  }
}
</style>
