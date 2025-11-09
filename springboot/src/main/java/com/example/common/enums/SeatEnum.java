package com.example.common.enums;

public enum SeatEnum {
   STATUS_NO("occupy"),
   STATUS_OK("free"),
    ;
   public String status;
   SeatEnum(String status){ this.status = status;}

}
