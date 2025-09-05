<template>
  <el-main>
    <el-form :model="searchParm" :inline="true" size="default">
      <el-form-item>
        <el-input  placeholder="请输入关键字" v-model="searchParm.name"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button icon="Search" @click="searchBtn">搜索</el-button>
        <el-button icon="Close" type="danger" plain @click="resetBtn">重置</el-button>
        <el-button icon="Plus" type="primary" @click="addBtn">新增</el-button>
      </el-form-item>
    </el-form>

    <el-table :height="tableHeight" :data="tableList" border stripe>
      <el-table-column prop="account" label="账号"></el-table-column>
      <el-table-column prop="name" label="姓名"></el-table-column>
      <el-table-column prop="email" label="邮箱"></el-table-column>
      <el-table-column label="操作" width="220" align="center">
        <template #default="scope"> 
          <el-button type="primary" icon="Edit" size="default" @click="editBtn(scope.row)">编辑</el-button>
          <el-button type="danger" icon="Delete" size="default" @click="deleteBtn(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      @size-change="sizeChange"
      @current-change="currentChange"
      :current-page.sync="searchParm.currentPage"
      :page-sizes="[10, 20, 40, 80, 100]"
      :page-size="searchParm.pageSize"
      layout="total, sizes, prev, pager, next, jumper"
      :total="searchParm.total" background>
    </el-pagination>

    <SysDialog
    :title="dialog.title"
    :width="dialog.width"
    :height="dialog.height"
    :visible="dialog.visible"
    @on-close="onClose"
    @on-confirm="commit"
    >
      <template v-slot:content>
        <el-form 
        ref="addRef" 
        :model="addModel" 
        :rules="rules" 
        label-width="80px" 
        :inline="false" 
        size="default"
        >
          <el-row>
            <el-col :span="12" :offset="0">
              <el-form-item prop="name" label="姓名">
                <el-input v-model="addModel.name"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item prop="account" label="账号">
                <el-input v-model="addModel.account"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12" :offset="0">
              <el-form-item prop="id" label="角色">
                <SelectChecked 
                  ref="selectRef" 
                  :options="options" 
                  :bindValue="bindValue"
                  @selected="selected"
                ></SelectChecked>
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item prop="email" label="邮箱">
                <el-input v-model="addModel.email"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row v-if="tags == '0'">
            <el-col :span="12" :offset="0">
              <el-form-item prop="password" label="密码">
                <el-input type="password" v-model="addModel.password"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </template>
    </SysDialog>
  </el-main>
  
</template>

<script setup lang="ts">
import { ref,reactive, onMounted, nextTick } from 'vue'
import SysDialog from '@/components/SysDialog.vue'
import useDialog from '@/hooks/useDialog'
import SelectChecked from '@/components/SelectChecked.vue'
import { selectApi } from '@/api/role'
import { ElMessage } from 'element-plus'
import { addApi,queryApi,getUserRolesApi,editApi,deleteApi } from '@/api/user'
import useInstance from '@/hooks/useInstance'

let options = ref([])
const selectRef =ref()

const searchParm = reactive({
  currentPage: 1,
  pageSize: 10,
  name: '',
  total: 0
})

const addRef = ref()
const addModel = reactive({
  userId:'',
  name:'',
  account:'',
  password:'',
  email:'',
  remark:'',
  id:''
})

const tableList = ref([])
const query = async()=>{ 
  let res =await queryApi(searchParm)
  if(res && res.code == 200) {
    console.log(res)
    tableList.value = res.data.rows
    searchParm.total = res.data.total
  }
}

const rules = reactive({
  name: [
    { 
      required: true, 
      message: '请输入姓名', 
      trigger: ['blur', 'change'] 
    }
  ],
  email: [
    { 
      required: true, 
      message: '请输入邮箱', 
      trigger: ['blur', 'change'] 
    }
  ],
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
  id: [
    { 
      required: true, 
      message: '请输选择角色', 
      trigger: ['blur', 'change'] 
    }
  ],
})

const {dialog,onClose,onShow} = useDialog()
const tags = ref('')

const select = async() => { 
  let res = await selectApi()
  if(res && res.code == 200) {
    options.value = res.data
  }
}
const bindValue = ref([])
const roleIds = ref('')
const getUserRoles = async(user) => { 
  let res = await getUserRolesApi(user)
  if(res && res.code == 200) {
    bindValue.value = res.data
    roleIds.value = res.data.join(",")
  }
}
const addBtn = ()=>{ 
  tags.value = '0'
  dialog.title = '新增用户'
  dialog.height = 200
  onShow()
  options.value = []
  bindValue.value = []
  select()
  nextTick(()=>{ 
    selectRef.value.clear()
  })
  addRef.value.resetFields()
}
const editBtn = async(row) => {
  options.value = []
  bindValue.value = []
  await select()
  await getUserRoles(row)
  tags.value = '1'
  dialog.title = '编辑用户'
  dialog.height = 200
  onShow()
  nextTick(()=>{ 
    Object.assign(addModel,row)
    addModel.id = roleIds.value
    addModel.password = ''
  })
  addRef.value.resetFields()
}

const { global } = useInstance()
const deleteBtn = async(row) => { 
  console.log(row)
  const confirm = await global.$myconfirm('是否删除该数据?')
  if(confirm){
    const res = await deleteApi(row)
    if(res && res.code == 200){
      ElMessage.success(res.data.msg || '删除成功')
      query()
    }
  }
}
const sizeChange =(size) => { 
  searchParm.pageSize = size
  query()
}
const currentChange =(page) => { 
  searchParm.currentPage = page
  query()
}
const selected = (value) => {
  console.log(value)
  addModel.id = value.join(',')
}

const commit = () => { 
  addRef.value?.validate(async(valid) => {
    if(valid) {
      console.log('验证通过')
      let res = null
      if(tags.value == '0'){
        res = await addApi(addModel)
      }else{ 
        res = await editApi(addModel)
      }
      if(res && res.code == 200) {
        ElMessage.success(res.data.msg || '添加成功')
        query()
        onClose()
      }
    }
  })
}
const searchBtn = () => {
  query()
}
const resetBtn = () => {
  searchParm.name = ''
  searchParm.currentPage = 1
  query()
}
const tableHeight = ref(0)
onMounted(() => { 
  query()
  nextTick(() => { 
    tableHeight.value = window.innerHeight - 230
  })
})
</script>

<style scoped>

</style>