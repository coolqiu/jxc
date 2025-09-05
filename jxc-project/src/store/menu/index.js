import { defineStore } from 'pinia'
import { getMenuListApi } from '@/api/menu'
import Layout from '@/layout/index.vue'
import Center from '@/layout/center/index.vue'

const modules = import.meta.glob('../../views/**/*.vue')

export const menuStore = defineStore('menuStore', {
  state: () => {
    return {
      collapse: false,
      menuList: [
        { 
          path: '/dashboard',
          component: () => import('@/views/dashboard/index.vue'),
          name: 'dashboard',
          meta: { 
            title: '首页',
            icon: '#icondashboard',
            roles: ['sys:dashboard']
          }
        }
      ]
    }
  },
  getters: {
    getCollapse(state){
      return state.collapse
    },
    getMenu(state){
      return state.menuList
    }
  },
  actions: {
    setCollapse(collapse){
      this.collapse = collapse
    },
    getMenuList(router,userId){
      return new Promise((resolve, reject) => { 
        getMenuListApi(userId).then(res=>{ 
          let accessRouter;
          if(res && res.code == 200){ 
            accessRouter = generateRoute(res.data,router)
            this.menuList = this.menuList.concat(accessRouter)
          }
          resolve(this.menuList)
        }).catch(error=>{ 
          reject(error)
        })
      })
    }
  }
})
export function generateRoute(routes,router) { 
  const res = [];
  routes.forEach(route => { 
    const tmp = { ...route }
    const component = tmp.component
    if(route.component){
      if(component == 'Layout'){
        tmp.component = Layout;
      }else{
        tmp.component = modules[`../../${component}`]
      }
    }
    if(tmp.children && tmp.children.length > 0){
      if(route.component != 'Layout'){
        tmp.children = Center
      }
      tmp.children = generateRoute(tmp.children,router)
    }
    res.push(tmp)
    router.addRoute(tmp)
  });
  return res
}

