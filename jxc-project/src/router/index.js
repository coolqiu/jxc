import { createRouter,createWebHistory } from "vue-router"
import Layout from '@/layout/index.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path:'/login',
      name:'login',
      component: () => import('@/views/login/index.vue')   
    },
    {
      path:'/',
      component: Layout,
      children:[]
    }
  ]
})


// const router = createRouter({
//   history: createWebHistory(),
//   routes: [
//     {
//       path:'/login',
//       name:'login',
//       component: () => import('@/views/login/index.vue')
//     },
//     {
//       path: '/layout',
//       name: 'layout',
//       component: Layout,
//       children: [
//         {
//           path: 'user',
//           name: 'user',
//           component: () => import('@/views/sys/User/index.vue'),
//           meta: {
//             title: '用户管理',
//             icon: 'UserFilled',
//             roles: ['sys:user'],
//           }
//         },
//         {
//           path: 'role',
//           name: 'role',
//           component: () => import('@/views/sys/Role/index.vue'),
//           meta: {
//             title: '角色管理',
//             icon: 'Wallet',
//             roles: ['sys:role'],
//           }
//         },
//         {
//           path: 'menu',
//           name: 'menu',
//           component: () => import('@/views/sys/Menu/index.vue'),
//           meta: {
//             title: '菜单管理',
//             icon: 'Menu',
//             roles: ['sys:menu'],
//           }
//         },
//         {
//           path: 'type',
//           name: 'type',
//           component: () => import('@/views/sys/Type/index.vue'),
//           meta: {
//             title: '材料类别',
//             icon: 'List',
//             roles: ['sys:type'],
//           }
//         },
//         {
//           path: 'product',
//           name: 'product',
//           component: () => import('@/views/jxc/Product/index.vue'),
//           name: 'product',
//           meta: {
//             title: '库存汇总',
//             icon: 'List',
//             roles: ['sys:product'],
//           }
//         },
//         {
//           path: 'out',
//           name: 'out',
//           component: () => import('@/views/jxc/Out/index.vue'),
//           name: 'out',
//           meta: {
//             title: '出库单',
//             icon: 'Right',
//             roles: ['sys:out'],
//           }
//         },
//         {
//           path: 'in',
//           name: 'in',
//           component: () => import('@/views/jxc/In/index.vue'),
//           name: 'in',
//           meta: {
//             title: '入库单',
//             icon: 'Back',
//             roles: ['sys:in'],
//           }
//         },
//         {
//           path: 'audit',
//           name: 'audit',
//           component: () => import('@/views/jxc/Audit/index.vue'),
//           name: 'audit',
//           meta: {
//             title: '单据审核',
//             icon: 'Checked',
//             roles: ['sys:audit'],
//           }
//         },
//       ]
//     },
//     {
//       path: '/',
//       redirect: '/layout',
//     },
//   ]
// })

export default router