import axios from 'axios'
import { ElMessage } from'element-plus'
import { userStore } from '@/store/user'
//axios的配置项
const config = {
  baseURL:'/api',//请求接口的地址
  timeout:10000,//请求超时
  withCredentials:true
}
class Http{
  constructor(config){
    //创建axios实例
    this.instance = axios.create(config)
    //配置拦截器
    this.interceptors()
  }
  interceptors(){ 
    //请求发送之前的处理:请求头携带token
    this.instance.interceptors.request.use(
      (config)=>{ 
        let store = userStore()
        //获取token
        let token = store.getToken;
        if(token){ 
          config.headers['token'] = token
        }
        return config
      }),
      (error)=>{ 
        error.data = {}
        error.data.msg = '服务器异常,请联系管理员'
        return error
      }
    //请求返回之后的处理
    this.instance.interceptors.response.use(
      (res)=>{ 
        if(res.data.code == 200){ 
          return res.data
        }else{ 
          // Show detailed error message from backend
          const errorMsg = res.data.msg || res.data.message || '接口报错'
          ElMessage.error(errorMsg)
          return Promise.reject(res.data)
        }
      }),
      (error)=>{ 
        console.log('进入错误')
        error.data = {}
        
        // Try to get detailed error message from backend first
        const backendMessage = error?.response?.data?.msg || error?.response?.data?.message
        
        if(error && error.response) {
          switch (error.response.status) { 
            case 400: 
              error.data.msg = backendMessage || '错误请求'
              ElMessage.error(error.data.msg)
              break
            case 401: 
              error.data.msg = backendMessage || '未授权，请重新登录'
              ElMessage.error(error.data.msg)
              break
            case 403: 
              error.data.msg = backendMessage || '拒绝访问'
              ElMessage.error(error.data.msg)
              break
            case 404: 
              error.data.msg = backendMessage || '请求错误，未找到接口'
              ElMessage.error(error.data.msg)
              break
            case 405: 
              error.data.msg = backendMessage || '请求方法未允许'
              ElMessage.error(error.data.msg)
              break
            case 408: 
              error.data.msg = backendMessage || '请求超时'
              ElMessage.error(error.data.msg)
              break
            case 500: 
              error.data.msg = backendMessage || '后台接口出错'
              ElMessage.error(error.data.msg)
              break
            case 501: 
              error.data.msg = backendMessage || '网络未实现'
              ElMessage.error(error.data.msg)
              break
            case 502: 
              error.data.msg = backendMessage || '网络错误'
              ElMessage.error(error.data.msg)
              break
            case 503: 
              error.data.msg = backendMessage || '服务不可用'
              ElMessage.error(error.data.msg)
              break
            case 504: 
              error.data.msg = backendMessage || '网络超时'
              ElMessage.error(error.data.msg)
              break
            case 505: 
              error.data.msg = backendMessage || 'http版本不支持该请求'
              ElMessage.error(error.data.msg)
              break
            default:
              error.data.msg = backendMessage || `连接错误${error.response.status}`
              ElMessage.error(error.data.msg)
          }
        } else {
          error.data.msg = "连接到服务器失败"
          ElMessage.error(error.data.msg)
        }
        return Promise.resolve(error)
      }
  } 
  post(url,data) {
    return this.instance.post(url, data)
  }
  put(url,data) {
    return this.instance.put(url, data)
  }
  get(url,params) {
    return this.instance.get(url, {params})
  }
  delete(url) {
    return this.instance.delete(url)
  }
  upload(url,params) {
    return this.instance.post(url, params, {
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  }
}
export default new Http(config)
