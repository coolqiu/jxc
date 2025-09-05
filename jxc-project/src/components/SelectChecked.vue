<template>
  <el-select 
    v-model="selectedOptions" 
    multiple 
    placeholder="请选择"
    :popper-append-to-body="false"
    @remove-tag="removeTag"
    style="width: 100%;"
  >
    <el-option
      v-for="item in options"
      :key="item.value"
      :label="item.label"
      :value="item.value"
    >
      <el-checkbox v-model="item.check" @change="isChecked(item)">
        {{ item.label }}
      </el-checkbox>
    </el-option>
    <div class="is-all">
      <div @click="selectAll(true)">全选</div>
      <div @click="selectAll(false)">反选</div>
    </div>
  </el-select>
</template>

<script setup lang="ts"> 
import { onMounted, ref, watch } from "vue";
type SelectIem = {
  label: string | number;
  value: string;
  check: boolean;
};
let props = defineProps({
  options:{
    type: Array<SelectIem>,
    required: true
  },
  width:{
    type: Number,
    default() {
      return 220
    }
  },
  bindValue:{
    type: Array<string | number>,
    default() {
      return []
    }
  }
});
const emit = defineEmits(["selected"]);
let selectedOptions = ref<Array<string | number>>([]);
const isChecked = (item: SelectIem) => {
  if(item.check && selectedOptions.value.indexOf(item.value) == -1) {
    selectedOptions.value.push(item.value);
  }else if(!item.check) {
    selectedOptions.value.forEach((elm,idx) => {
      if(elm == item.value) {
        selectedOptions.value.splice(idx,1);
      }
    });
  }
  emit("selected",selectedOptions.value)
};
const removeTag = (value: any) => { 
  props.options.forEach((elm) => {
    if(elm.value == value) {
      elm.check = false;
    }
  });
  emit("selected",selectedOptions.value)
};
const selectAll = (isAll: boolean) => { 
  if(isAll) { 
    selectedOptions.value = [];
    props.options.forEach((item:SelectIem) => { 
      item.check = true;
      selectedOptions.value.push(item.value);
    });
    console.log(selectedOptions.value);
  }else { 
    let arr: Array<string | number> = [];
    props.options.forEach((item) => { 
      item.check = false;
      if(!selectedOptions.value.includes(item.value)) {
        arr.push(item.value);
      }
    });
    selectedOptions.value = arr;
  }
  emit("selected", selectedOptions.value)
};
const clear = () => { 
  selectedOptions.value = [];
};
defineExpose({
  clear
});
watch(
  () => props.bindValue,
  () => {
    selectedOptions.value = props.bindValue;
    console.log(props.bindValue)
    props.bindValue.forEach((item) => { 
      props.options.find((dom)=>{
        if(dom.value == item){
          dom.check = true;
        }
      })
    });
  },
  { immediate: true }
)
</script>

<style lang="scss">
.is-all {
  display: flex;  
  padding-left: 10px;
  div {
    cursor: pointer;
    margin: 6px 10px;
    transition: 0.2s;
    &:hover {
      opacity: 0.7;
    }
  }
}
</style>