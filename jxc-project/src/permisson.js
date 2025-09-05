import router from "./router";
import { userStore } from "./store/user";
import { menuStore } from "./store/menu";

const whiteList = ['/login'];
router.beforeEach(async(to, from, next) => { 
  const usStore = userStore()
  const muStore = menuStore()
  const token = usStore.getToken;
  if (token) { 
    if (to.path === '/login' || to.path === '/') { 
      next();
    }else{ 
      const hasRoles = usStore.getCodeList.length > 0
      console.log(hasRoles)
      if(hasRoles){ 
        next()
      }else{ 
        try{
          console.log('111')
          await usStore.getInfo()
          await muStore.getMenuList(router,usStore.getUserId)
          next({ ...to, replace: true })
        }catch(error){ 
          localStorage.clear()
          next('/login')
        }
      }
    }
  }else{
    if (whiteList.includes(to.path)) { 
      next();
    } else { 
      next('/login');
    }
  }
});