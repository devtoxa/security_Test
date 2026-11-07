package com.example.security_test.domain;

import com.example.security_test.dto.MemberDTO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.stream.Collectors;

@Getter
@Setter
public class CustomUser extends User {
    private MemberDTO memberDTO;
    public CustomUser(MemberDTO dto) {
        super(dto.getUserid(), dto.getUserpw(), dto.getAuthList()
                .stream().map(auth -> new SimpleGrantedAuthority(auth.getAuth()))
                .collect(Collectors.toList()));
        memberDTO = dto;
    }
}
