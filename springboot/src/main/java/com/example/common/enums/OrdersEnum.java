package com.example.common.enums;

public enum OrdersEnum {
   STATUS_CHECKING("Wait to be seated"),
   STATUS_IN("Be seated"),
    STATUS_OUT("Have left"),
    ;
   public String status;
   OrdersEnum(String status){ this.status = status;}

}
