package com.member.model;

import java.util.List;

public interface MemberDAO {
	void add(MemberVO member);
	void update(MemberVO member);
	void delete(Integer memberId);
	
	//	單筆查詢(以會員編號來查詢)
	MemberVO getByMemberId(Integer memberId);

	//	多筆查詢
	List<MemberVO> getAll();
}
