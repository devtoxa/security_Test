package com.example.security_test.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class MemberDTO {
    private  String userid;
    private  String userpw;
    private  String username;
    private  String regdate;
    private  String updateDate;
    private  boolean enabled;
    private  List<AuthDTO> authList;
}
