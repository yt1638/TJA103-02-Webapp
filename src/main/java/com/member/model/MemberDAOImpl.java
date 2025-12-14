package com.member.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MemberDAOImpl implements MemberDAO {
//	INSERT_STMT目前只有五個欄位資料，會員編號(memer_id)因為是流水號(auto_increment)、會員等級(member_class_id)在資料庫中預設是1、會員建立時間(create_time)在資料庫中會帶入current_timestamp，會員累積消費(acc_consumption)在資料庫中預設是0、會員狀態(status)在資料庫中預設是0(啟用)。因此這五個欄位資料，在這邊INSERT_STMT中未加入。
	public static final String INSERT_STMT = "INSERT INTO member(email, password, name, phone, birthdate) VALUES (?, ?, ?, ?, ?)";
//	UPDATE_STMT: memberId、email、birthdate、createTime這些欄位資料不讓使用者做修改
	public static final String UPDATE_STMT = "UPDATE member SET member_class_id = ?, password= ?, name= ?, phone= ?, status = ?, acc_consumption = ? WHERE member_id = ?";
	public static final String DELETE_STMT = "DELETE FROM member WHERE member_id = ?";
	public static final String FIND_BY_MEMBERID = "SELECT * FROM member WHERE member_id = ?";
	public static final String Get_ALL = "SELECT * FROM member ORDER BY member_id";

	public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/member?serverTimezone=Asia/Taipei";
	public static final String USER = "root";
	public static final String PASSWORD = "123456";
	
	// 一次性載入	
	static {
		try {
			Class.forName(DRIVER);
		}catch(ClassNotFoundException ce) {
			ce.printStackTrace();
		}
	}
	
	
	@Override
	public void add(MemberVO member) {
		// 自動關閉連線
		try(Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement pstmt = con.prepareStatement(INSERT_STMT);){
			
//			pstmt.setInt(1, member.getMemberId());
//			pstmt.setInt(2, member.getMemberClassId());
			pstmt.setString(1, member.getEmail());
			pstmt.setString(2, member.getPassword());
			pstmt.setString(3, member.getName());
			pstmt.setString(4, member.getPhone());
			pstmt.setDate(5, member.getBirthdate());
//			pstmt.setInt(6, member.getStatus());
//			pstmt.setTimestamp(9, member.getCreateTime());
//			pstmt.setInt(10, member.getAccConsumption());
			
			pstmt.executeUpdate();
			
		} catch(SQLException se){
			se.printStackTrace();
		}
		
	}
	
	
	@Override
	public void update(MemberVO member) {
		try(Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement pstmt = con.prepareStatement(UPDATE_STMT);){
			
			
			pstmt.setInt(1, member.getMemberClassId());
//			pstmt.setString(2, member.getEmail());
			pstmt.setString(2, member.getPassword());
			pstmt.setString(3, member.getName());
			pstmt.setString(4, member.getPhone());
//			pstmt.setDate(6, member.getBirthdate());
			pstmt.setInt(5, member.getStatus());
//			pstmt.setTimestamp(8, member.getCreateTime());
			pstmt.setInt(6, member.getAccConsumption());
			pstmt.setInt(7, member.getMemberId());
			
			pstmt.executeUpdate();
			
		} catch(SQLException se){
			se.printStackTrace();
		}
		
	}
	
	
	@Override
	public void delete(Integer memberId) {
		try(Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement pstmt = con.prepareStatement(DELETE_STMT);){
			
			pstmt.setInt(1, memberId);
			pstmt.executeUpdate();
			
		} catch(SQLException se){
			se.printStackTrace();
		}
		
	}
	
	
	@Override
	public MemberVO getByMemberId(Integer memberId) {
		
		MemberVO member = null;
		try(Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement pstmt = con.prepareStatement(FIND_BY_MEMBERID);){
			
			pstmt.setInt(1, memberId);
			
			try(ResultSet rs = pstmt.executeQuery();){
				
				while(rs.next()) {
					member = new MemberVO();
					member.setMemberId(memberId);
					member.setMemberClassId(rs.getInt("member_class_id"));
					member.setEmail(rs.getString("email"));
					member.setPassword(rs.getString("password"));
					member.setName(rs.getString("name"));
					member.setPhone(rs.getString("phone"));
					member.setBirthdate(rs.getDate("birthdate"));
					member.setStatus(rs.getInt("status"));
					member.setCreateTime(rs.getTimestamp("create_time"));
					member.setAccConsumption(rs.getInt("acc_consumption"));
				}
				
			}
			
		} catch(SQLException se){
			se.printStackTrace();
		}
		return member;
	}
	
	
	@Override
	public List<MemberVO> getAll() {
		List<MemberVO> memberList = new ArrayList<>();
		
		try(Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement pstmt = con.prepareStatement(Get_ALL);
				ResultSet rs = pstmt.executeQuery();){
				
				while(rs.next()) {
					MemberVO member = new MemberVO();
					member.setMemberId(rs.getInt("member_id"));
					member.setMemberClassId(rs.getInt("member_class_id"));
					member.setEmail(rs.getString("email"));
					member.setPassword(rs.getString("password"));
					member.setName(rs.getString("name"));
					member.setPhone(rs.getString("phone"));
					member.setBirthdate(rs.getDate("birthdate"));
					member.setStatus(rs.getInt("status"));
					member.setCreateTime(rs.getTimestamp("create_time"));
					member.setAccConsumption(rs.getInt("acc_consumption"));
					memberList.add(member);
				}
		} catch(SQLException se){
			se.printStackTrace();
		}
		return memberList;
	}

}
