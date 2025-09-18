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
    <MenuItem :menuList="menuList"></MenuItem>
  </el-menu>
</template>

<script setup lang="ts">
import { computed, onMounted } from 'vue'
import { menuStore } from '@/store/menu/index'
import { userStore } from '@/store/user/index'
import { useRoute, useRouter } from 'vue-router'
import MenuItem from './MenuItem.vue'
import MenuLogo from './MenuLogo.vue'

const store = menuStore()
const isCollapse = computed(() => store.getCollapse)
const route = useRoute()
const router = useRouter()
const usStore = userStore()
const defaultActive = computed(() => route.path)

// 直接用store里的menuList
const menuList = computed(() => store.menuList)

onMounted(async () => {
  const userId = route.query.userId || route.params.userId || usStore.userId
  console.log('onMounted获取userId:', userId)
  if (!userId) {
    console.warn('userId为空，无法获取菜单列表')
    return
  }
  await store.getMenuList(router, userId)
})
 
// let menuList = reactive([
//   {
//     path: '/sys',
//     component: 'Layout',
//     name: 'sys',
//     meta: {
//       title: '系统管理',
//       icon: 'Setting',
//       roles: ['sys:manage'],
//     },
//     children: [
//       {
//         path: '/user',
//         component: '/system/User/index.vue',
//         meta: {
//           title: '用户管理',
//           icon: 'UserFilled',
//           roles: ['sys:user'],
//           path2: '/layout/user',
//         },
//       },
//       {
//         path: '/role',
//         component: 'system/Role/index.vue',
//         meta: {
//           title: '角色管理',
//           icon: 'Wallet',
//           roles: ['sys:role'],
//           path2: '/layout/role',
//         },
//       },
//       {
//         path: '/type',
//         component: 'system/Type/index.vue',
//         meta: {
//           title: '材料类别',
//           icon: 'MoreFilled',
//           roles: ['sys:type'],
//           path2: '/layout/type',
//         },
//       },
//       {
//         path: '/meun',
//         component: 'system/Meun/index.vue',
//         meta: {
//           title: '菜单管理',
//           icon: 'Menu',
//           roles: ['sys:meun'],
//           path2: '/layout/menu',
//         },
//       },
//     ]
//   },
//   {
//     path: '/jxc',
//     component: 'Layout',
//     name: 'jxc',
//     meta: {
//       title: '出入库管理',
//       icon: 'Setting',
//       roles: ['sys:jxc'],
//     },
//     children: [
//       {
//         path: '/product',
//         component: 'jxc/Product/index.vue',
//         name: 'product',
//         meta: {
//           title: '库存汇总',
//           icon: 'List',
//           roles: ['sys:product'],
//           path2: '/layout/product',
//         }
//       },
//       {
//         path: '/out',
//         component: 'jxc/Out/index.vue',
//         name: 'out',
//         meta: {
//           title: '出库单',
//           icon: 'Right',
//           roles: ['sys:out'],
//           path2: '/layout/out',
//         }
//       },
//       {
//         path: '/in',
//         component: 'jxc/In/index.vue',
//         name: 'in',
//         meta: {
//           title: '入库单',
//           icon: 'Back',
//           roles: ['sys:in'],
//           path2: '/layout/in',
//         }
//       },
//       {
//         path: '/audit',
//         component: 'jxc/Audit/index.vue',
//         name: 'audit',
//         meta: {
//           title: '单据审核',
//           icon: 'Checked',
//           roles: ['sys:audit'],
//           path2: '/layout/audit',
//         }
//       },
//     ]
//   }
// ])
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