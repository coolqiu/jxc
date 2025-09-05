<template>
  <el-main>
    <el-button type="primary" icon="Plus" size="default" @click="addBtn">新增</el-button>

    <el-table 
      style="margin-top: 20px;"
      :data="tableList" 
      row-key="menuId" 
      border 
      stripe
    >
      <el-table-column label="菜单名称" prop="text"></el-table-column>
      <el-table-column label="菜单图标" prop="icon">
        <template #default="scope">
          <el-icon v-if="scope.row.icon">
            <component :is="scope.row.icon"></component>
          </el-icon>
        </template>
      </el-table-column>
      <el-table-column label="菜单类型" prop="type">
        <template #default="scope">
          <el-tag v-if="scope.row.type == 0" type="danger" size="default">目录</el-tag>
          <el-tag v-if="scope.row.type == 1" type="success" size="default">菜单</el-tag>
          <el-tag v-if="scope.row.type == 2" type="primary" size="default">按钮</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="组件路径" prop="url"></el-table-column>
      <el-table-column label="菜单序号" prop="order"></el-table-column>
      <el-table-column label="操作" align="center" width="220">
        <template #default="scope">
          <el-button type="primary" icon="Edit" size="default" @click="editBtn(scope.row)">编辑</el-button>
          <el-button type="danger" icon="Delete" size="default" @click="deleteBtn(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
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
          :model="addModel" 
          ref="addForm" 
          :rules="rules" 
          label-width="80px" 
          :inline="false" 
          size="default"
        >
          <el-form-item prop="type" label="菜单类型">
            <el-radio-group v-model="addModel.type"> 
              <el-radio :label="'0'">目录</el-radio>
              <el-radio :label="'1'">菜单</el-radio>
              <el-radio :label="'2'">按钮</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-row :gutter="20">
            <el-col :span="12" :offset="0">
              <el-form-item label="上级菜单" prop="pid">
                <el-tree-select
                  ref="treeSelectRef"
                  @check-change="treeClick"
                  v-model="addModel.pid"
                  :data="treeList"
                  :check-on-click-node="true"
                  show-checkbox
                  check-strictly
                />
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item label="菜单名称" prop="text">
                <el-input v-model="addModel.text"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row v-if="addModel.type !='2'" :gutter="20">
            <el-col :span="12" :offset="0">
              <el-form-item label="菜单图标" prop="icon">
                <el-input v-model="addModel.icon"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item label="路由名称" prop="name">
                <el-input v-model="addModel.name"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12" :offset="0">
              <el-form-item label="菜单序号" prop="order">
                <el-input v-model="addModel.order"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item label="菜单权限" prop="code">
                <el-input v-model="addModel.code"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col v-if="addModel.type =='1'" :span="12" :offset="0">
              <el-form-item label="组件路径" prop="url">
                <el-input v-model="addModel.url"></el-input>
              </el-form-item>
            </el-col>
            <el-col v-if="addModel.type !='2'" :span="12" :offset="0">
              <el-form-item label="路由地址" prop="path">
                <el-input v-model="addModel.path"></el-input>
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
import { getParentApi,addApi,listApi,editApi,deleteApi } from '@/api/menu'
import { ElMessage } from 'element-plus'
import useInstance from '@/hooks/useInstance'

const treeSelectRef = ref()
const tableList = ref([])
const getList = async() => { 
  let res = await listApi()
  if(res && res.code == 200) { 
    tableList.value = res.data
  }
}

const treeList = ref([])
const getParent = async() => { 
  let res = await getParentApi()
  if(res && res.code == 200){
    treeList.value = res.data
  }
}

const addForm = ref()
const addModel = reactive({
  menuId: '',
  pid: '',
  text: '',
  icon: '',
  url: '',
  type: '',
  order: '',
  flag: '',
  code: '',
  name: '',
  path: ''
})
const rules = reactive({
  type: [
    { 
      required: true, 
      message: '请选择菜单类型', 
      trigger: ['blur', 'change'] 
    }
  ],
  pid: [
    { 
      required: true, 
      message: '请选择上级菜单', 
      trigger: ['blur', 'change'] 
    }
  ],
  text: [
    { 
      required: true, 
      message: '请输入菜单名称', 
      trigger: ['blur', 'change'] 
    }
  ],
  icon: [
    { 
      required: true, 
      message: '请输入菜单图标', 
      trigger: ['blur', 'change'] 
    }
  ],
  url: [
    { 
      required: true, 
      message: '请输入组件路径', 
      trigger: ['blur', 'change'] 
    }
  ],
  order: [
    { 
      required: true, 
      message: '请输入菜单序号', 
      trigger: ['blur', 'change'] 
    }
  ],
  code: [
    { 
      required: true, 
      message: '请输入菜单权限', 
      trigger: ['blur', 'change'] 
    }
  ],
  name: [
    { 
      required: true, 
      message: '请输入路由名称', 
      trigger: ['blur', 'change'] 
    }
  ],
  path: [
    { 
      required: true, 
      message: '请输入路由地址', 
      trigger: ['blur', 'change'] 
    }
  ]
})

const treeClick = (item) => { 
  console.log(item)
  addModel.pid = item.menuId
}
const {dialog,onClose,onShow} = useDialog()
const tags = ref('')
const addBtn = () => {
  tags.value = '0'
  dialog.title = '新增菜单'
  getParent()
  onShow()
  addForm.value?.resetFields()
}
const editBtn = async(row) => { 
  tags.value = '1'
  dialog.title = '编辑菜单'
  await getParent()
  onShow()
  nextTick(()=>{ 
    Object.assign(addModel,row)
  })
  addForm.value?.resetFields()
}
const commit = () => { 
  addForm.value?.validate(async(valid) => { 
    if(valid) { 
      console.log('验证通过')
      console.log(addModel)
      let res = null
      if(tags.value == '0'){
        res = await addApi(addModel)
      }else{ 
        res = await editApi(addModel)
      }
      if(res && res.code == 200) { 
        ElMessage.success(res.data.msg || '添加成功')
        getList()
        onClose()
      }
    }
  })
}
const { global } = useInstance()
const deleteBtn = async(row) => { 
  console.log(row)
  const confirm = await global.$myconfirm('是否删除该数据?')
  if(confirm){
    const res = await deleteApi(row)
    if(res && res.code == 200){
      ElMessage.success(res.data.msg || '删除成功')
      getList()
      onClose()
    }
  }
}

onMounted(() => { 
  getList()
})
</script>

<style scoped>

</style>