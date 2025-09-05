import { reactive } from 'vue'
export default function useDialog(){

  const dialog = reactive({
    title: '标题',
    visible: false,
    width:630,
    height:280,
  })

  const onShow = () => {
    dialog.visible = true
  }

  const onClose = () => {
    dialog.visible = false
  }

  const onConfirm = () => {
    dialog.visible = false
  }
  
  return { dialog, onShow, onClose, onConfirm }
}