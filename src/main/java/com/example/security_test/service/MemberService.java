package com.example.security_test.service;

import com.example.security_test.domain.CustomUser;
import com.example.security_test.dto.MemberDTO;
import com.example.security_test.mapper.MemberMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MemberService implements UserDetailsService {
    @Autowired
    private MemberMapper memberMapper;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("loadUserByUserName");
        MemberDTO member = memberMapper.read(username);
        return member == null? null : new CustomUser(member);
    }
}
