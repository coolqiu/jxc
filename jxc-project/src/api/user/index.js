import http from "@/http";
export const addApi = (parm)=>{
  return http.post('/user/add',parm)
}
export const queryApi = (parm)=>{
  return http.get('/user/query',parm)
}
export const getUserRolesApi = (parm)=>{
  return http.get('/user/getUserRoles',parm)
}
export const editApi = (parm)=>{
  return http.put('/user/edit',parm)
}
export const deleteApi = (parm)=>{
  return http.post('/user/delete',parm)
}
export const getImgApi = ()=>{
  return http.post('/user/getImage')
}
export const loginApi = (parm)=>{
  return http.post('/user/login',parm)
}
export const getAssignTreeApi = (parm)=>{
  return http.get('/user/getAssignTree',parm)
}
export const updatePasswordApi = (parm)=>{
  return http.post('/user/updatePassword',parm)
}
export const getInfoApi = (parm)=>{
  return http.get('/user/getInfo',parm)
}

