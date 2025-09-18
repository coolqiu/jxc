import { defineStore } from 'pinia'
import axios from 'axios'
import router from '@/router'

const indexStore = defineStore('index', {
  persist: true,
  state: () => {
    //公共变量
    return {
      name: 'index',
      password: '',
      avatarUrl: '',
    }
  },
  actions: {
    //公共方法
  }
})

export default indexStore

export const useUserStore = defineStore('user', {
  state: () => ({
    user:null,
    menus: []
  }),
  actions: {
    async login(account,password){
      const res = await axios.post('/auth/login',{account,password})
      localStorage.setItem('token',res.data.token)
      this.user = res.data.user
      this.menus = (await axios.get('/menu/user')).data
      this.menus.forEach(menu => { 
        if(!menu.pid) router.addRoute('Layout',{path:menu.path,name:menu.name,component:menu.url})
      })
    },
    async fetchMenus(){
      this.menus = (await axios.get('/menu/user')).data
    },
    logout(){
      localStorage.removeItem('token')
      this.user = null
      this.menus = []
    }
  }
})