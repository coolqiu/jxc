<template>
  <el-main>
    <el-form :model="searchParm" :inline="true" size="default">
      <el-form-item>
        <el-input placeholder="请输入关键字" v-model="searchParm.name"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button icon="Search" @click="searchBtn">搜索</el-button>
        <el-button icon="Close" type="danger" plain @click="resetBtn">重置</el-button>
        <el-button icon="Plus" type="primary" @click="addBtn">新增</el-button>
      </el-form-item>
    </el-form>
    
    <el-table :height="tableHeight" :data="tableList" border stripe>
      <el-table-column prop="name" label="角色名称"></el-table-column>
      <el-table-column prop="flag" label="角色标识"></el-table-column>
      <el-table-column label="操作" width="320" align="center">
        <template #default="scope"> 
          <el-button type="primary" icon="Edit" size="default" @click="editBtn(scope.row)">编辑</el-button>
          <el-button type="success" icon="Edit" size="default" @click="assignBtn(scope.row)">分配菜单</el-button>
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
          <el-form-item prop="name" label="角色名称">
            <el-input v-model="addModel.name"></el-input>
          </el-form-item>
          <el-form-item prop="flag" label="角色标识">
            <el-input v-model="addModel.flag"></el-input>
          </el-form-item>
        </el-form>
      </template>
    </SysDialog>
    <AssignTree ref="assignTree"></AssignTree>
  </el-main>
</template>

<script setup lang="ts">
import { ref,reactive,onMounted, nextTick } from 'vue'
import SysDialog from '@/components/SysDialog.vue'
import useDialog from '@/hooks/useDialog'
import { addApi,queryApi,editApi,deleteApi } from '@/api/role/index'
import { ElMessage } from 'element-plus'
import useInstance from '@/hooks/useInstance'
import AssignTree from './AssignTree.vue'

const assignTree = ref()

const searchParm = reactive({
  currentPage: 1,
  pageSize: 10,
  name: '',
  total: 0
})
const tableHeight = ref(0)
const tableList = ref([])
const query = async() => { 
  let res = await queryApi(searchParm)
  if(res && res.code == 200) {
    console.log(res)
    tableList.value = res.data.rows
    searchParm.total = res.data.total
  }
}

const addRef = ref()
const addModel = reactive({
  id:'',
  name:'',
  flag:''
})
const rules = reactive({
  name: [
    { 
      required: true, 
      message: '请输入角色名称', 
      trigger: 'change' 
    }
  ]
})

const {dialog,onClose,onShow} = useDialog()
const tags = ref('')
const addBtn = () => {
  tags.value = '0'
  dialog.title = '新增角色'
  dialog.height = 200
  onShow()
  addRef.value.resetFields()
}
const editBtn = (row) => { 
  tags.value = '1'
  console.log(row)
  dialog.visible = true
  dialog.title = '编辑角色'
  dialog.height = 180
  nextTick(()=>{
    Object.assign(addModel,row)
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
const commit = () => { 
  addRef.value?.validate(async(valid) => {
    if(valid) {
      console.log(addModel)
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
const assignBtn = (row) => { 
  assignTree.value.show(row.id,row.name)
}

onMounted(() => { 
  nextTick(() => { 
    tableHeight.value = window.innerHeight - 230
  })
  query()
})
</script>

<style scoped>

</style>