package com.example.security_test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
public class MemberTest {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private  TestMapper testMapper;

    @Test
    public  void testInsertMember(){
        for(int i=0; i<100;i++){
            //비번 암호화
            String pw = passwordEncoder.encode("pw"+i);
            if(i<80){
                testMapper.insertDate("user"+i, pw, "일반사용자"+i); //id, pwd, 사용자구분
            }else if(i<90){
                testMapper.insertDate("manager"+i, pw, "운영자"+i);
            }else{
                testMapper.insertDate("admin"+i, pw, "관리자"+i);
            }
        }
    }
    @Test
    public  void  testInsertAuth(){
        for(int i=0; i<100; i++){
            if(i<80){
                testMapper.insertAuthData("user"+i, "ROLE_USER");
            }else if(i<90){
                testMapper.insertAuthData("manager"+i, "ROLE_MANAGER");
            }else{
                testMapper.insertAuthData("admin"+i, "ROLE_ADMIN");
            }
        }
    }
}
