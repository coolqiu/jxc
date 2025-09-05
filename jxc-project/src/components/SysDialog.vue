<template>
  <el-dialog
    v-model="props.visible"
    :title="props.title"
    :width="props.width + 'px'"
    :before-close="onClose"
    append-to-body
    :close-on-click-modal="false"
  >
    <div :style="{height: props.height + 'px'}">
      <slot name="content"></slot>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button type="danger" @click="onClose">取消</el-button>
        <el-button type="primary" @click="onConfirm">确定</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { defineEmits,defineProps } from 'vue'

interface DialogProps{
  title?:string,
  visible:boolean,
  width?:number,
  height?:number
}

const props = withDefaults(defineProps<DialogProps>(),{
  title:'标题',
  visible:false,
  width:630,
  height:280
})

const emit = defineEmits(['onClose','onConfirm'])

const onClose = () => {
  emit('onClose')
}
const onConfirm = () => {
  emit('onConfirm')
}

</script>

<style scoped lang="scss">
.container {
  overflow-x: initial;
  overflow-y: auto;
}
.el-dialog {
  border-top-left-radius: 7px !important;
  border-top-right-radius: 7px !important;
  .el-dialog__header {
    margin-right: 0px;
    border-top-left-radius: 7px !important;
    border-top-right-radius: 7px !important;
    background-color: #009688 !important;
    .el-dialog__title {
      color: #009688;
      font-size: 16px;
      font-weight: 600;
    }
  }
  .el-dialog__headerbtn { 
    .el-dialog__close { 
      color: #fff;
    }
  }
  .el-dialog__body { 
    padding: 10px;
  }
  .el-dialog__footer { 
    border-top: 1px solid #e8eaec !important;
    padding: 10px;
  }
}
</style>