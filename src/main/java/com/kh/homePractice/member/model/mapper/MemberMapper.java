package com.kh.homePractice.member.model.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import com.kh.homePractice.member.model.vo.Member;

@Mapper
public interface MemberMapper {
	
	@Insert("""
			   INSERT INTO MEMBER (
			   		MEMBER_NO,
			   		MEMBER_ID,
			   		MEMBER_PWD,
			   		MEMBER_NAME
			   		)
			   	VALUES (
			   		SEQ_MEMBER_NO.NEXTVAL,
			   		#{memberId},
			   		#{memberPwd},
			   		#{memberName}
						)
			""")
	int insertMember(Member member);
}
