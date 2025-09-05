<template>
  <div class="close">
    <el-dropdown>
      <span class="el-dropdown-link">
        <el-icon class="el-icon--right">
          <Close />
        </el-icon>
        关闭
      </span>
      <template #dropdown>
        <el-dropdown-menu>
          <el-dropdown-item @click="closeCurrent">关闭当前</el-dropdown-item>
          <el-dropdown-item @click="closeAll">关闭所有</el-dropdown-item>
        </el-dropdown-menu>
      </template>
    </el-dropdown>
  </div>
</template>

<script setup lang="ts">
import { useRoute,useRouter } from 'vue-router'
import {tabStore } from '@/store/tabs/index'

const store = tabStore()
const route = useRoute()
const router = useRouter()
const closeCurrent = () => { 
  const targetName = route.path
  const tabs = store.getTab
  let activeName = route.path
  if (activeName === targetName) {
    tabs.forEach((tab, index) => {
      if (tab.path === targetName) {
        const nextTab = tabs[index + 1] || tabs[index - 1]
        if (nextTab) {
          activeName = nextTab.path
        }
      }
    })
  }
  store.tabList = tabs.filter(tab => tab.path !== targetName)
  router.push({ path: activeName })
}

const closeAll = () => { 
  store.tabList.splice(0,store.tabList.length)
}

</script>

<style scoped lang="scss">
.el-dropdown-link {
  cursor: pointer;
  display: flex;
  align-items: center;
}
.el-dropdown-link:focus{
  outline: none;
}
.close{
  width: 60px;
  height: 40px;
  position: fixed;
  top: 100;
  right: 0;
  z-index: 999;
  display: flex;
  align-items: center;
  justify-content: center;
  border-left: 1px solid #e4e7ed;
  padding-right: 10px;
}
</style>