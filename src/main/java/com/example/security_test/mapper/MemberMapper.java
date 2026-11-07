package com.example.security_test.mapper;

import com.example.security_test.dto.MemberDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberMapper {
    MemberDTO read(String id);

}
