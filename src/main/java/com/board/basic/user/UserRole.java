package com.board.basic.user;

import lombok.Getter;

//관리자 권한을 가진 사용자가 다른 user의 게시글을 수정 가능하도록
@Getter
public enum UserRole {
    //관리자
    ADMIN("ROLE_ADMIN"),
    //상수
    USER("ROLE_USER");

    UserRole(String value) {
        this.value = value;
    }

    private String value;
}