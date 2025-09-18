import { defineStore } from 'pinia'
import { getMenuListApi } from '@/api/menu'
import Layout from '@/layout/index.vue'
import Center from '@/layout/center/index.vue'

const modules = import.meta.glob('../../views/**/*.vue')

export const menuStore = defineStore('menuStore', {
  state: () => ({
    collapse: false,
    menuList: []
  }),
  getters: {
    getCollapse(state) {
      return state.collapse
    },
    getMenu(state) {
      return state.menuList
    }
  },
  actions: {
    setCollapse(collapse) {
      this.collapse = collapse
    },
    async getMenuList(router, userId) {
      try {
        const res = await getMenuListApi(userId)
        if (res && res.code == 200) {
          const accessRouter = generateRoute(res.data, router)
          this.menuList = accessRouter
        }
        return this.menuList
      } catch (error) {
        this.menuList = []
        return []
      }
    }
  }
})

export function generateRoute(routes, router) {
  const res = []
  routes.forEach(route => {
    const tmp = { ...route }
    const component = tmp.component
    if (route.component) {
      if (component === 'Layout') {
        tmp.component = Layout
      } else {
        tmp.component = modules[`../../${component}`]
      }
    }
    if (tmp.children && Array.isArray(tmp.children) && tmp.children.length > 0) {
      tmp.children = generateRoute(tmp.children, router)
    }
    res.push(tmp)
    if (router) router.addRoute(tmp)
  })
  return res
}