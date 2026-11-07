package com.example.security_test;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.Mapping;


@Mapper
public interface TestMapper {
    @Insert("insert into tbl_member(userid,userpw,username) values(#{userid},#{userpw},#{username})")
    void insertDate(@Param("userid") String userid,
                    @Param("userpw") String userpw,
                    @Param("username") String username);

    @Insert("insert into tbl_member_auth(userid, auth) values(#{userid},#{auth})")
    void insertAuthData(@Param("userid") String userid ,
                        @Param("auth") String auth);
}

