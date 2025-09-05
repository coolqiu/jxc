import http from "@/http";

export const addApi = (parm)=>{
  return http.post('/role/add',parm)
}
export const queryApi = (parm)=>{
  return http.get('/role/query',parm)
}
export const editApi = (parm)=>{
  return http.put('/role/edit',parm)
}
export const deleteApi = (parm)=>{
  return http.post('/role/delete',parm)
}
export const selectApi = ()=>{
  return http.get('/role/select')
}
export const saveMenuRoleApi = (parm)=>{
  return http.post('/role/saveMenuRole',parm)
}