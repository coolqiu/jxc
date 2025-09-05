<template>
  <el-icon @click="setCollapse" style="cursor: pointer;" color="#FFF" size="30">
    <component :is="status ? Fold : Expand" />
  </el-icon>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { Expand, Fold } from '@element-plus/icons-vue'
import { menuStore } from '@/store/menu/index'

const store = menuStore()
const status = computed(() => {
  return !store.getCollapse
})

const setCollapse = () => {
  store.setCollapse(!store.getCollapse)
}
</script>

<style scoped>

</style>