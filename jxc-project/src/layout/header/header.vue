<template>
  <div class="header-container">
    <div class="left">
      <Collapse></Collapse>
    </div>
    <div class="right">
      <span style="padding-right: 15px; color: #FFF;">欢迎您,{{ name }}</span>
      <LoginOut></LoginOut>
    </div>
  </div>
</template>

<script setup lang="ts">
import Collapse from './Collapse.vue';
import LoginOut from './LoginOut.vue';
import { userStore } from '@/store/user';
import { computed } from 'vue';

const store = userStore();
const name = computed(() => {
  return store.name;
});

</script>

<style scoped lang="scss">
.header-container { 
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  .left { 
    display: flex;
    align-items: center;
    justify-content: center;
  }
  .right{
    display: flex;
    align-items: center;
  }
}


</style>