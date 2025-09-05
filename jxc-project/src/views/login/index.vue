<template>
  <div class="logincontainer">
    <el-form class="loginform" :model="loginModel" ref="form" :rules="rules" :inline="false" size="large">
      <el-form-item>
        <div class="logintitle">系统登陆</div>
      </el-form-item>
      <el-form-item prop="account">
        <el-input placeholder="请输入账号" v-model="loginModel.account"></el-input>
      </el-form-item>
      <el-form-item prop="password">
        <el-input type="password" placeholder="请输入密码" v-model="loginModel.password"></el-input>
      </el-form-item>
      <el-form-item prop="code">
        <el-row style="width: 100%;">
          <el-col :span="16" :offset="0">
            <el-input placeholder="请输入验证码" v-model="loginModel.code"></el-input>
          </el-col>
          <el-col style="padding-left: 10px;" :span="8" :offset="0">
            <img class="images" @click="getImg" :src="imgsrc" />
          </el-col>
        </el-row>
      </el-form-item>
      <el-row :gutter="20">
        <el-col :span="12" :offset="0">
          <el-button class="mybtn" type="primary" @click="commit">登录</el-button>
        </el-col>
        <el-col :span="12" :offset="0">
          <el-button class="mybtn" type="danger" plain>重置</el-button>
        </el-col>
      </el-row>
      
    </el-form>
    
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive,ref} from 'vue'
import { getImgApi,loginApi } from '@/api/user'
import {userStore} from '@/store/user'
import { useRouter } from 'vue-router'

const router = useRouter()
const store = userStore()
const form = ref()
const loginModel = reactive({
  account: 'admin',
  password: '123',
  code: ''
})
const rules = reactive({
  account: [
    { 
      required: true, 
      message: '请输入账号', 
      trigger: ['blur', 'change'] 
    }
  ],
  password: [
    { 
      required: true, 
      message: '请输入密码', 
      trigger: ['blur', 'change'] 
    }
  ],
  code: [
    { 
      required: true, 
      message: '请输入验证码', 
      trigger: ['blur', 'change'] 
    }
  ]
})
const imgsrc = ref('')
const getImg = async() => { 
  let res = await getImgApi()
  if(res && res.code === 200){
    imgsrc.value = res.data
  }
}
const commit = async()=>{ 
  form.value?.validate(async(valid) => { 
    if(valid){ 
      let res = await loginApi(loginModel)
      if(res && res.code == 200) { 
        console.log(res)
        store.setUserId(res.data.userId)
        store.setName(res.data.name)
        store.setToken(res.data.token)
        store.setCodeList(res.data.userInfo.permissions)
        router.push('/')
      }
    }
  })
}
onMounted(()=>{ 
  getImg()
})
</script>

<style scoped lang="scss">
.logincontainer{
  height: 100%;
  background-color: #FFF;
  background-image: url(../../assets/login.png);
  display: flex;
  justify-content: center;
  align-items: center;
  .loginform{
    height: 320px;
    width: 450px;
    padding: 20px 35px;
    background-color: #FFF;
    border-radius: 10px;
    .logintitle{
      display: flex;
      justify-content: center;
      color: #606266;
      width: 100%;
      font-size: 24px;
      font-weight: 600;
    }
    .images{
      height: 40px;
      width: 100%;
      cursor: pointer;
    }
    .mybtn{
      width: 100%;
    }
  }
}

</style>