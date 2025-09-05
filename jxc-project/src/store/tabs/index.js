import { defineStore } from "pinia";

export const tabStore = defineStore('tabStore',{
  state: () => {
    return {
      tabList: []
    }
  },
  getters: {
    getTab(state){
      return state.tabList
    }
  },
  actions: {
    addTab(tab){
      if(this.tabList.some(item => item.path === tab.path)){
        return
      }
      this.tabList.push(tab)
    }
  },
  persist: {
    enabled: true,
    strategies: [
      {
        storage: localStorage,
        paths: ['tabList']
      }
    ]
  }
})