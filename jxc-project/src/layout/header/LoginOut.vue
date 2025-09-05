<template>
  <el-dropdown>
    <span class="el-dropdown-link">
      个人中心
    </span>
    <template #dropdown>
      <el-dropdown-menu>
        <el-dropdown-item @click="updateBtn">修改密码</el-dropdown-item>
        <el-dropdown-item @click="loginoutBtn">退出登录</el-dropdown-item>
      </el-dropdown-menu>
    </template>
  </el-dropdown>
  <SysDialog
  :title="dialog.title"
  :width="dialog.width"
  :height="dialog.height"
  :visible="dialog.visible"
  @on-close="onClose"
  @on-confirm="commit"
  >
    <template v-slot:content>
        <el-form :model="upModel" ref="form" :rules="rules" label-width="80px" :inline="false" size="default">
          <el-form-item prop="oldPassword" label="原密码">
            <el-input type="password" v-model="upModel.oldPassword"></el-input>
          </el-form-item>
          <el-form-item prop="password" label="新密码">
            <el-input type="password" v-model="upModel.password"></el-input>
          </el-form-item>
          <el-form-item prop="confirm" label="确定密码">
            <el-input type="password" v-model="upModel.confirm"></el-input>
          </el-form-item>
        </el-form>
    </template>
  </SysDialog>
</template>

<script setup lang="ts">
import SysDialog from '@/components/SysDialog.vue'
import useDialog from '@/hooks/useDialog'
import { reactive,ref } from 'vue'
import { ElMessage } from 'element-plus'
import { updatePasswordApi } from '@/api/user/index'
import { useRouter } from 'vue-router'
import { userStore } from "@/store/user"
import useInstance from '@/hooks/useInstance'

const {global} = useInstance()
const store = userStore()
const router = useRouter()
const form = ref()
const upModel = reactive({
  userId: '',
  oldPassword: '',
  password: '',
  confirm: ''
})
const rules = reactive({ 
  oldPassword: [
    { 
      required: true, 
      message: '请输入原密码', 
      trigger: ['blur', 'change'] 
    }
  ],
  password: [
    { 
      required: true, 
      message: '请输入新密码', 
      trigger: ['blur', 'change'] 
    }
  ],
  confirm: [
    { 
      required: true, 
      message: '请确定新密码', 
      trigger: ['blur', 'change'] 
    }
  ]
})
const { dialog,onClose,onShow } = useDialog()
const updateBtn = () => {
  dialog.height = 180
  dialog.title = '修改密码'
  onShow() 
}
const commit = () => { 
  upModel.userId = store.userId
  form.value?.validate(async(valid) => { 
    if(valid){ 
      if(upModel.password !== upModel.confirm){
        ElMessage.warning('新密码与确定密码不一致')
        return
      }
      let res = await updatePasswordApi(upModel)
      if(res && res.code == 200){
        ElMessage.success(res.data.msg || '密码修改成功')
        localStorage.clear()
        window.location.href = '/login'
        // router.push({ path: '/login'})
      }
    }
  })
}
const loginoutBtn = async()=>{ 
  const confirm = await global.$myconfirm('是否退出登录?')
  if(confirm){
    localStorage.clear()
    router.push({ path: '/login'})
  }
}
</script>

<style scoped lang="scss">
.el-dropdown-link:focus { 
  color: #FFF;
  outline: none;
  cursor: pointer;
}
</style>