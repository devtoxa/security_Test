package com.example.security_test;

import com.example.security_test.dto.MemberDTO;
import com.example.security_test.mapper.MemberMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MemberMapperTest {
    @Autowired
    private MemberMapper memberMapper;

    @Test
    public void testRead() {
        MemberDTO member = memberMapper.read("admin90");
        System.out.println(member);
        System.out.println(member.getUserpw());
        for (int i = 0; i < member.getAuthList().size(); i++) {
            System.out.println(member.getAuthList().get(i).getAuth());
        }
    }

}
