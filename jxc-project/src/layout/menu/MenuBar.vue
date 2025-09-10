<template>
  <MenuLogo></MenuLogo>
  <el-menu
    :default-active="defaultActive"
    class="el-menu-vertical-demo"
    :collapse="isCollapse"
    @open="handleOpen"
    @close="handleClose"
    background-color="#304156"
    router
  >
    <MenuItem :menuList="menuList" v-if="menuList && menuList.length > 0"></MenuItem>
    <div v-else style="text-align: center; color: #8c939d; padding: 20px;">
      <el-icon><Loading /></el-icon>
      <div>菜单加载中...</div>
    </div>
  </el-menu>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { menuStore } from '@/store/menu/index'
import { useRoute} from 'vue-router'
import MenuItem from './MenuItem.vue'
import MenuLogo from './MenuLogo.vue'
import { Loading } from '@element-plus/icons-vue'

const store = menuStore()
const isCollapse = computed(() => {
  return store.getCollapse
})

const route = useRoute()
const defaultActive = computed(() => {
  const { path } = route
  return path
})

// Use dynamic menu list from store instead of static array
const menuList = computed(() => {
  return store.getMenu
})

const handleOpen = (key: string, keyPath: string[]) => {
  console.log(key, keyPath)
}
const handleClose = (key: string, keyPath: string[]) => {
  console.log(key, keyPath)
}

</script>

<style scoped lang="scss">
.el-menu-vertical-demo:not(.el-menu--collapse) {
  width: 230px;
  min-height: 400px;
}
.el-menu {
  border-right: none;
}
:deep(.el-sub-menu .el-sub-menu__title){
  color:#f4f4f5 !important;
}
:deep(.el-menu .el-menu-item){
  color:#bfcbd9
}
:deep(.el-menu-item.is-active){
  color:#409eff !important;
}
:deep(.is-opened .el-menu-item){
  background-color: #1f2d3d !important;
}
</style>