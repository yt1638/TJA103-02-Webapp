package com.member.controller;


import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

import com.member.model.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MemberServlet extends HttpServlet{
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		doPost(req, res);
	}
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		
		req.setCharacterEncoding("UTF-8");
		String action = req.getParameter("action");
		
		
		if("getOne_For_Display".equals(action)) {	//來自select_page.jsp的請求
			
			// 使用LinkedList，在頭尾進行新增或刪除時效率較好
			List<String> errorMsgs = new LinkedList <String>();
			req.setAttribute("errorMsgs", errorMsgs);
			
			
//	================== 1.接收請求參數(輸入格式的錯誤處理) =======================
			String str = req.getParameter("memberId");
			
			if(str == null || (str.trim()).length() == 0) {
				errorMsgs.add("請輸入會員編號");
			}
			
			if(!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/backend/member/select_page.jsp");
				failureView.forward(req, res);
				return;	//程式中斷
			}
			
			Integer memberId = null;
			try{
				memberId = Integer.valueOf(str);
			}catch (Exception e) {
				errorMsgs.add("會員編號格式不正確");
			}
			
			if(!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/backend/member/select_page.jsp"); 
				failureView.forward(req, res);
				return; //程式中斷
			}
			
			
//			================== 2.開始查詢資料 ===============================					
			MemberService memberSvc = new MemberService();
			MemberVO memberVO = memberSvc.getOneMember(memberId);
			if(memberVO == null) {
				errorMsgs.add("查無資料");
			}
			
			if(!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/backend/member/select_page.jsp");
				failureView.forward(req, res);
				return; //程式中斷
			}
			
			
//			================== 3.查詢完成，準備轉交(傳遞成功畫面) ===============
			req.setAttribute("memberVO", memberVO);
			String url = "/backend/member/listOneMember.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);
			successView.forward(req, res);		
		}
		
		
		if("getOne_For_Update".equals(action)) {	//來自listAllMember.jsp的請求
			
			List<String> errorMsgs = new LinkedList<String>();
			
			req.setAttribute("errorMsgs", errorMsgs);
			
//			================== 1.接收請求參數(輸入格式的錯誤處理) ===============
			Integer memberId = Integer.valueOf(req.getParameter("memberId"));
			
//			================== 2.開始查詢資料 ==============================
			MemberService memberSvc = new MemberService();
			MemberVO memberVO = memberSvc.getOneMember(memberId);
			
//			================== 3.查詢完成，準備轉交(傳遞成功畫面) ===============
			req.setAttribute("memberVO", memberVO);
			String url = "/backend/member/update_member_input.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);
			successView.forward(req, res);
		}
		
		
		if("update".equals(action)) {	//來自update_member_input.jsp的請求
			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);
			
//			================== 1.接收請求參數(輸入格式的錯誤處理) ===============
			Integer memberId = Integer.valueOf(req.getParameter("memberId").trim());
			Integer memberClassId = Integer.valueOf(req.getParameter("memberClassId").trim());
			
			String memberPwd = req.getParameter("memberPwd");
			String memberPwdReg = "^[a-zA-Z0-9_]{6,20}$";
			if(memberPwd == null || memberPwd.trim().length() == 0) {
				errorMsgs.add("密碼: 請勿空白");
			}else if(!memberPwd.trim().matches(memberPwdReg)) {
				errorMsgs.add("密碼: 只能是英文字母、數字和_ , 且長度必需在6到20之間");
			}
			
			String memberName = req.getParameter("memberName");
			String memberNameReg = "^[(\u4e00-\u9fa5)(a-zA-Z0-9_)]{2,10}$";
			if(memberName == null || memberName.trim().length() == 0) {
				errorMsgs.add("會員姓名: 請勿空白");
			}else if(!memberName.trim().matches(memberNameReg)) {
				errorMsgs.add("會員姓名: 只能是中、英文字母、數字和_ , 且長度必需在2到10之間");
			}
			
			String memberPhone = req.getParameter("memberPhone");
			String memberPhoneReg = "^09[0-9]{8}$";
			if(memberPhone == null || memberPhone.trim().length() == 0) {
				errorMsgs.add("電話: 請勿空白");
			}else if(!memberPhone.trim().matches(memberPhoneReg)) {
				errorMsgs.add("電話: 須為09開頭，後面再加上8個數字");
			}
			
			Integer memberStatus = Integer.valueOf(req.getParameter("memberStatus").trim());
			
			Integer memberSumPrice = 0;
			try {
				memberSumPrice = Integer.valueOf(req.getParameter("memberSumPrice"));
			} catch(NumberFormatException e) {
				memberSumPrice = 0;
				errorMsgs.add("累積消費金額請填數字");
			}
	
			
			MemberVO memberVO = new MemberVO();
			memberVO.setMemberId(memberId);
			memberVO.setMemberClassId(memberClassId);
			memberVO.setPassword(memberPwd);
			memberVO.setName(memberName);
			memberVO.setPhone(memberPhone);
			memberVO.setStatus(memberStatus);
			memberVO.setAccConsumption(memberSumPrice);
			
	
			if(!errorMsgs.isEmpty()) {
				req.setAttribute("memberVO", memberVO);	//將含有輸入錯誤格式的memberVO物件存入req
				RequestDispatcher failureView = req.getRequestDispatcher("/backend/member/update_member_input.jsp");
				failureView.forward(req, res);
				return;	//程式中斷
			}
			
//			================== 2.開始修改資料 ==============================
			MemberService memberSvc = new MemberService();
			memberVO = memberSvc.updateMember(memberId, memberClassId, memberPwd, memberName, memberPhone, memberStatus, memberSumPrice);
			
//			因為有些欄位不讓使用者做更新(信箱、生日、帳號創建時間)，因此更新完其他欄位後，當要用listOneMember.jsp呈現畫面時，須再取得一次完整的會員資料，否則剛剛所述的三個欄位會得到空值(null)。
			MemberVO newMemberVO = memberSvc.getOneMember(memberId);
			
//			================== 3.修改完成，準備轉交(傳遞成功畫面) ===============
			req.setAttribute("memberVO", newMemberVO);	//資料庫更新成功後，將正確的memberVO物件存入req
			String url = "/backend/member/listOneMember.jsp";
			RequestDispatcher succcessView = req.getRequestDispatcher(url);
			succcessView.forward(req, res);
		}
		
		
		if("insert".equals(action)) {	//來自addMember.jsp的請求
			
			List <String> errorMsgs = new LinkedList <String>();
			req.setAttribute("errorMsgs", errorMsgs);
			
//			================== 1.接收請求參數(輸入格式的錯誤處理) ===============
			String memberAcc = req.getParameter("memberAcc");
			String memberAccReg = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$";
			if(memberAcc == null || memberAcc.trim().length() == 0) {
				errorMsgs.add("帳號(信箱): 請勿空白");
			}else if(!memberAcc.trim().matches(memberAccReg)) {
				errorMsgs.add("信箱: 只能是英文字母、數字和+_.-所組合 , 且須包含@");
			}
			
			String memberPwd = req.getParameter("memberPwd");
			String memberPwdReg = "^[a-zA-Z0-9_]{6,20}$";
			if(memberPwd == null || memberPwd.trim().length() == 0) {
				errorMsgs.add("密碼: 請勿空白");
			}else if(!memberPwd.trim().matches(memberPwdReg)) {
				errorMsgs.add("密碼: 只能是英文字母、數字和_ , 且長度必需在6到20之間");
			}
			
			String memberName = req.getParameter("memberName");
			String memberNameReg = "^[(\u4e00-\u9fa5)(a-zA-Z0-9_)]{2,10}$";
			if(memberName == null || memberName.trim().length() == 0) {
				errorMsgs.add("會員姓名: 請勿空白");
			}else if(!memberName.trim().matches(memberNameReg)) {
				errorMsgs.add("會員姓名: 只能是中、英文字母、數字和_ , 且長度必需在2到10之間");
			}
			
			String memberPhone = req.getParameter("memberPhone");
			String memberPhoneReg = "^09[0-9]{8}$";
			if(memberPhone == null || memberPhone.trim().length() == 0) {
				errorMsgs.add("電話: 請勿空白");
			}else if(!memberPhone.trim().matches(memberPhoneReg)) {
				errorMsgs.add("電話: 須為09開頭，後面再加上8個數字");
			}
			
			java.sql.Date memberBirthdate = null;
			String birthStr = req.getParameter("memberBirthdate");
			if(birthStr == null || birthStr.trim().isEmpty()) {
				errorMsgs.add("請選擇日期!");
			}else {
				try {
					memberBirthdate = java.sql.Date.valueOf(birthStr.trim());
				} catch (IllegalArgumentException e) {
					errorMsgs.add("日期格式有誤，請確認格式是否為YYYY-MM-DD");
				}
			}
			
			
			MemberVO memberVO = new MemberVO();
			memberVO.setEmail(memberAcc);
			memberVO.setPassword(memberPwd);
			memberVO.setName(memberName);
			memberVO.setPhone(memberPhone);
			memberVO.setBirthdate(memberBirthdate);
			
			if(!errorMsgs.isEmpty()) {
				req.setAttribute("memberVO", memberVO);	//將含有輸入錯誤格式的memberVO物件存入req
				RequestDispatcher failureView = req.getRequestDispatcher("/backend/member/addMember.jsp");
				failureView.forward(req, res);
				return;
			}
//			================== 2.開始新增資料 ==============================
			MemberService memberSvc = new MemberService();
			memberVO = memberSvc.addMember(memberAcc, memberPwd, memberName, memberPhone, memberBirthdate);
			
//			================== 3.新增完成，準備轉交(傳遞成功畫面) ===============
			String url = "/backend/member/listAllMember.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);	//資料庫新增資料成功後，轉交listAllMember.jsp
			successView.forward(req, res);
		}
		
		
		if("delete".equals(action)) {	//來自listAllMember.jsp
			
			List <String> errorMsgs = new LinkedList <String>();
			req.setAttribute("errorMsgs", errorMsgs);
			
//			================== 1.接收請求參數 ===============
			Integer memberId = Integer.valueOf(req.getParameter("memberId"));
			
//			================== 2.開始刪除資料 ==============================
			MemberService memberSvc = new MemberService();
			memberSvc.deleteMember(memberId);
			
//			================== 3.刪除完成，準備轉交(傳遞成功畫面) ===============
			String url = "/backend/member/listAllMember.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);	//刪除成功後，轉交listAllMember.jsp
			successView.forward(req, res);
		}
		
	}
		
}
