package com.kh.homePractice.member.model.vo;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Member {
	private Long memberNo;
	private String memberPwd;
	private String memberName;
	private String role;
	private String status;
	private Date createDate;
}
