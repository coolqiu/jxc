<template>
  <SysDialog
    :title="dialog.title"
    :width="dialog.width"
    :height="dialog.height"
    :visible="dialog.visible"
    @on-close="onClose"
    @on-confirm="commit"
  >
    <template v-slot:content>
      <el-tree 
        ref="treeRef"
        node-key="menuId"
        show-checkbox 
        :data="assignTreeData.list" 
        :props="defaultProps" 
        default-expand-all
      />
    </template>
  </SysDialog>
</template>

<script setup lang="ts">
import { getAssignTreeApi } from '@/api/user/index'
import { saveMenuRoleApi } from '@/api/role/index'
import { onMounted, reactive,ref,nextTick } from 'vue';
import SysDialog from '@/components/SysDialog.vue';
import useDialog from '@/hooks/useDialog';
import { userStore } from '@/store/user';
import { ElMessage,ElTree } from 'element-plus'

const treeRef = ref<InstanceType<typeof ElTree>>()
const store = userStore()
const {dialog,onClose,onShow} = useDialog()
const defaultProps = {
  children: 'children',
  label: 'text',
}
const assignTreeData = reactive({
  list : [],
  assignTreeChecked: []
})
const parms = reactive({
  userId: '',
  id: ''
})
const getAssignTree = async() => { 
  let res = await getAssignTreeApi(parms)
    if(res && res.code == 200){
    assignTreeData.list = res.data.menuList
    assignTreeData.assignTreeChecked = res.data.checkList
    await nextTick()
    let newArr = [];
    if (assignTreeData.assignTreeChecked.length > 0) {
      assignTreeData.assignTreeChecked.forEach(item => {
        const node = treeRef.value.getNode(item);
        if (node.isLeaf) {
          newArr.push(item);
        }
      });
      treeRef.value.setCheckedKeys(newArr,true);
    }
  }
}

const commitParm = reactive({
  id: '',
  list: []
})
const show = async(id, name) => { 
  commitParm.id = id
  assignTreeData.assignTreeChecked = []
  assignTreeData.list = []
  commitParm.list = []
  parms.id = id
  parms.userId = store.userId
  dialog.title = '为【'+name+'】分配菜单'
  dialog.height = 450
  dialog.width = 300
  onShow()
  await nextTick()
  await getAssignTree()
}
defineExpose({
  show
})

const commit = async() => { 
  const checkIds = treeRef.value?.getCheckedKeys()
  const halfCheckIds = treeRef.value?.getHalfCheckedKeys()
  let ids = checkIds?.concat(halfCheckIds)
  console.log('ids',ids)
  commitParm.list = ids
  if(ids.length == 0){
    ElMessage.warning('请选择菜单')
    return
  }
  let res = await saveMenuRoleApi(commitParm)
  if(res && res.code == 200){
    ElMessage.success(res.data.msg || '分配成功')
    onClose()
  }
}
onMounted(() => { 
  
})
</script>