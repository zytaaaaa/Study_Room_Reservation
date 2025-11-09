package com.example.common.enums;

public enum ResultCodeEnum {
    SUCCESS("200", "Successful"),

    PARAM_ERROR("400", "Parameter exception"),
    TOKEN_INVALID_ERROR("401", "Invalid token"),
    TOKEN_CHECK_ERROR("401", "token authentication failed. Please log in again"),
    PARAM_LOST_ERROR("4001", "Parameter missing"),

    SYSTEM_ERROR("500", "System Exception"),
    USER_EXIST_ERROR("5001", "The user name already exists"),
    USER_NOT_LOGIN("5002", "User not logged in"),
    USER_ACCOUNT_ERROR("5003", "The account or password is incorrect"),
    USER_NOT_EXIST_ERROR("5004", "The user does not exist."),
    PARAM_PASSWORD_ERROR("5005", "The old password was entered incorrectly"),
    TIME_CHECK_ERROR("5007","The time you chose is not reasonable"),
    ;

    public String code;
    public String msg;

    ResultCodeEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
