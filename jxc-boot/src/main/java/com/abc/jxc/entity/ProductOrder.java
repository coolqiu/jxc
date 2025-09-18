package com.abc.jxc.entity;

import lombok.Data;

import java.util.Date;

@Data
public class ProductOrder {
    private String id;
    private String typeId;
    private Integer number;
    private Integer price;
    private String creater;
    private String createrId;
    private Integer orderType;//1:入库,2:出库
    private Date createDate;
    private Integer status;//1:在途,2:驳回,3:结束
    private String rejectReason;//添加驳回原因
}
