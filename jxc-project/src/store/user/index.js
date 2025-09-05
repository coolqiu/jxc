import { defineStore } from 'pinia'
import { getInfoApi,loginApi } from '@/api/user'

export const userStore = defineStore('userStore', {
  state: () => {
    return {
      userId:'',
      name: '',
      token: '',
      codeList: []
    }
  },
  getters: {
    getUserId(state){
      return state.userId
    },
    getName(state){
      return state.name
    },
    getToken(state){
      return state.token
    },
    getCodeList(state){
      return state.codeList
    }
  },
  actions: {
    setUserId(userId){
      this.userId = userId
    },
    setName(name){
      this.name = name
    },
    setToken(token){
      this.token = token
    },
    setCodeList(codeList){
      this.codeList = codeList
    },
    getInfo(){
      return new Promise((resolve, reject) => { 
        console.log(this.userId)
        getInfoApi().then(res=>{ 
          console.log(res)
          if(res && res.code == 200){
            this.codeList = res.data.userInfo.permissions
          }
          resolve(this.codeList)
          console.log(this.codeList)
        }).catch(error=>{ 
          reject(error)
        })
      })
    }
  },
  persist: {
    enabled: true,
    strategies: [
      {
        storage: localStorage,
        paths: ['userId','name','token']
      }
    ]
  }
})


