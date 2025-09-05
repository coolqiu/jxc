import { defineStore } from 'pinia'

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