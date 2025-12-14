package com.member.model;

import java.util.List;

public class MemberJDBCDAO {
	public static void main(String[] args) {
		MemberDAO dao = new MemberDAOImpl();
		
		// 新增資料
		MemberVO member1 = new MemberVO();
////	member1.setMemberId();
////	member1.setMemberClassId(0);
//		member1.setEmail("flower123@gmail.com");
//		member1.setPassword("flower567");
//		member1.setName("張小花");
//		member1.setPhone("0914725836");
//		member1.setBirthdate(java.sql.Date.valueOf("2000-01-01"));
////	member1.setStatus(0);
////	member1.setCreateTime(new java.sql.Timestamp(System.currentTimeMillis()));
////		System.currentTimeMillis()會回傳一個long數字，表示從1970/01/01 00:00:00至現在的毫秒數。再將此毫秒數轉成SQL Timestamp物件。
////	member1.setAccConsumption(500);
//		dao.add(member1);
		
		
		// 修改資料
//		MemberVO member2 = new MemberVO();
//		member2.setMemberId(4);
//		member2.setMemberClassId(1);
////		member2.setEmail("flower123@gmail.com");
//		member2.setPassword("flower368");
//		member2.setName("張小花");
//		member2.setPhone("0914888666");
////		member2.setBirthdate(java.sql.Date.valueOf("2000-01-01"));
//		member2.setStatus(0);
////		member1.setCreateTime(new java.sql.Timestamp(System.currentTimeMillis()));
//		member2.setAccConsumption(1500);
//		dao.update(member2);
		
		
		// 刪除資料
//		dao.delete(4);
		
		
		// 查詢單筆資料
//		MemberVO member3 = dao.getByMemberId(3);
//		System.out.println("會員編號: " + member3.getMemberId() + ",");
//		System.out.println("會員等級編號: " + member3.getMemberClassId() + ",");
//		System.out.println("會員信箱: " + member3.getEmail() + ",");
//		System.out.println("會員密碼: " + member3.getPassword() + ",");
//		System.out.println("會員姓名: " + member3.getName() + ",");
//		System.out.println("會員電話: " + member3.getPhone() + ",");
//		System.out.println("會員生日: " + member3.getBirthdate() + ",");
//		System.out.println("會員帳號狀態: " + member3.getStatus() + ",");
//		System.out.println("會員帳號建立時間: " + member3.getCreateTime() + ",");
//		System.out.println("會員累積消費: " + member3.getAccConsumption() + ",");
//		System.out.println("==========================");
		
		
		// 查詢多筆資料
//		List <MemberVO> members = dao.getAll();
//		for (MemberVO mem : members) {
//			System.out.println("會員編號: " + mem.getMemberId() + ",");
//			System.out.println("會員等級編號: " + mem.getMemberClassId() + ",");
//			System.out.println("會員信箱: " + mem.getEmail() + ",");
//			System.out.println("會員密碼: " + mem.getPassword() + ",");
//			System.out.println("會員姓名: " + mem.getName() + ",");
//			System.out.println("會員電話: " + mem.getPhone() + ",");
//			System.out.println("會員生日: " + mem.getBirthdate() + ",");
//			System.out.println("會員帳號狀態: " + mem.getStatus() + ",");
//			System.out.println("會員帳號建立時間: " + mem.getCreateTime() + ",");
//			System.out.println("會員累積消費: " + mem.getAccConsumption() + ",");
//			System.out.println("==========================");
//		}
		
	}
}
