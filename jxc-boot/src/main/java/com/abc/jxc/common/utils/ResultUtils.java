package com.abc.jxc.common.utils;

import lombok.Data;

@Data
public class ResultUtils {
    private int code;
    private String msg;
    private Object data;

    public static ResultUtils success(Object data){
        ResultUtils resultUtils = new ResultUtils();
        resultUtils.setCode(200);
        resultUtils.setData(data);
        return resultUtils;
    }
    public static ResultUtils error(int code,String msg){
        ResultUtils resultUtils = new ResultUtils();
        resultUtils.setCode(code);
        resultUtils.setMsg(msg);
        return resultUtils;
    }

}
