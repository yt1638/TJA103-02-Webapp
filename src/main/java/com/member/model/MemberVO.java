package com.member.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

public class MemberVO implements Serializable {
	private Integer memberId;
	private Integer memberClassId;
	private String email;
	private String password;
	private String name;
	private String phone;
	private Date birthdate;
	private Integer status;
	private Timestamp createTime;
	private Integer accConsumption;


	
	public MemberVO() {
		
	}
	
	public MemberVO(Integer memberId, Integer memberClassId, String email, String password, String name, String phone,
			Date birthdate, Integer status, Timestamp createTime, Integer accConsumption) {
//		super();
		this.memberId = memberId;
		this.memberClassId = memberClassId;
		this.email = email;
		this.password = password;
		this.name = name;
		this.phone = phone;
		this.birthdate = birthdate;
		this.status = status;
		this.createTime = createTime;
		this.accConsumption = accConsumption;
	}

	
	
	public Integer getMemberId() {
		return memberId;
	}

	public void setMemberId(Integer memberId) {
		this.memberId = memberId;
	}

	public Integer getMemberClassId() {
		return memberClassId;
	}

	public void setMemberClassId(Integer memberClassId) {
		this.memberClassId = memberClassId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Date getBirthdate() {
		return birthdate;
	}

	public void setBirthdate(Date birthdate) {
		this.birthdate = birthdate;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Timestamp getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Timestamp createTime) {
		this.createTime = createTime;
	}

	public Integer getAccConsumption() {
		return accConsumption;
	}

	public void setAccConsumption(Integer accConsumption) {
		this.accConsumption = accConsumption;
	}
	

}


