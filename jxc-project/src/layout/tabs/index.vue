<template>
  <el-tabs
  v-model="activeTab"
  type="card"
  class="tabs"
  closable
  @Tab-remove="removeTab"
  @tab-click="clickBtn"
  >
    <el-tab-pane
      v-for="item in tabsList"
      :key="item.path"
      :label="item.title"
      :name="item.path"
    >
    </el-tab-pane>
  </el-tabs>
</template>

<script setup lang="ts">
import { computed, onMounted, ref, watch } from 'vue'
import {tabStore } from '@/store/tabs/index'
import { useRoute,useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
const store = tabStore()
const activeTab = ref('')
const tabsList = computed(() => {
  return store.getTab
})
const clickBtn = (pane) => {
  const {props} = pane
  router.push(props.name)
}

const removeTab = (targetName) => {
  const tabs = tabsList.value
  let activeName = activeTab.value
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
  activeTab.value = activeName
  store.tabList = tabs.filter(tab => tab.path !== targetName)
  router.push({ path: activeName })
}

const addTab = () => { 
  const { path,meta } = route;
  const tab = { 
    title: meta.title,
    path: path
  }
  store.addTab(tab)
}
watch(
  () => route.path, 
  () => {
    setActive()
    addTab()
  }
)
const setActive = () => { 
  activeTab.value = route.path
}
onMounted(() => { 
  setActive()
  addTab()
})
</script>

<style scoped lang="scss">
:deep(.el-tabs__header) {
  margin: 0;
}
:deep(.el-tabs__item) {
  height: 26px !important;
  line-height: 26px !important;
  text-align: center !important;
  border: 1px solid #d8dce5 !important;
  margin: 0 3px !important;
  color: #495060;
  font-size: 12px !important;
  padding: 0 10px !important;
}
:deep(.el-tabs__nav) {
  border: none !important;
}
:deep(.is-active) {
  border-bottom: 1px solid transparent !important;
  border: 1px solid #42b983 !important;
  background-color: #42b983 !important;
  color: #FFF !important;
}
:deep(.el-tabs__item:hover) { 
  color: #495060 !important;
}
:deep(.is-active:hover) { 
  color: #fff !important;
}
:deep(.el-tabs__nav-next) {
  line-height: 26px !important;
}
:deep(.el-tabs__nav-prev) { 
  line-height: 26px !important;
}
:deep(.el-tabs__header) {
  border-bottom: none !important;
}
</style>