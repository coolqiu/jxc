import http from "@/http";

export const getParentApi = ()=>{
  return http.get('/menu/getParent')
}
export const addApi = (parm)=>{
  return http.post('/menu/add',parm)
}
export const listApi = ()=>{
  return http.get('/menu/list')
}
export const editApi = (parm)=>{
  return http.put('/menu/edit',parm)
}
export const deleteApi = (parm)=>{
  return http.post('/menu/delete',parm)
}
export const getMenuListApi = (userId) => {
  return http.get('/menu/getMenuList', { userId })
}