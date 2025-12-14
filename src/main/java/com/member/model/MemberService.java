package com.member.model;

import java.sql.Date;
import java.util.List;

public class MemberService {
	
	private MemberDAO dao;
	
	public MemberService() {
		dao = new MemberDAOImpl();
	}
	
	public MemberVO addMember(String email, String password,
			String name, String phone, Date birthdate) {
		
		MemberVO memberVO = new MemberVO();
		
		memberVO.setEmail(email);
		memberVO.setPassword(password);
		memberVO.setName(name);
		memberVO.setPhone(phone);
		memberVO.setBirthdate(birthdate);
		dao.add(memberVO);
		
		return memberVO;
	}
	
	public MemberVO updateMember(Integer memberId, Integer memberClassId, String password, String name,
			String phone, Integer status, Integer accConsumption) {
		
		MemberVO memberVO = new MemberVO();
		
		memberVO.setMemberId(memberId);
		memberVO.setMemberClassId(memberClassId);
		memberVO.setPassword(password);
		memberVO.setName(name);
		memberVO.setPhone(phone);
		memberVO.setStatus(status);
		memberVO.setAccConsumption(accConsumption);
		dao.update(memberVO);
		
		return memberVO;
	}
	
	public void deleteMember(Integer memberId) {
		dao.delete(memberId);
	}
	
	public MemberVO getOneMember(Integer memberId) {
		return dao.getByMemberId(memberId);
	}
	
	public List<MemberVO> getAll(){
		return dao.getAll();
	}
}
