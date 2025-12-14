<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.member.model.*"%>

<%	
	MemberVO memberVO = (MemberVO) request.getAttribute("memberVO");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>修改會員資料</title>

<link rel="stylesheet" href="">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link
	href="https://fonts.googleapis.com/css2?family=Dancing+Script:wght@400..700&family=LXGW+WenKai+Mono+TC&display=swap"
	rel="stylesheet">

<style>
.content {
	width: 65vw;
	height: 90vh;
	margin: 2vh auto;
	border: 3px solid #7d7575;
	border-radius: 20px;
	padding: 10px 60px 30px;
	box-shadow: 5px 5px 30px rgba(0, 0, 0, 0.3);
	background-color: white;
}

.error{
	
	border-radius: 10px;
	background-color: rgba(251, 230, 211, 0.546);
	padding: 5px 20px;
}

h2 {
	font-size: 32px;
	font-family: "Dancing Script", "LXGW WenKai Mono TC", sans-serif;
	background: linear-gradient(0deg, rgba(255, 242, 129, 0.772) 0%,
		rgb(255, 0, 0) 100%);
	-webkit-background-clip: text;
	-moz-background-clip: text;
	background-clip: text;
	color: transparent;
	margin-bottom: 30px;
}

p, input{
	font-size: 17px;
	margin: 8px 0;
}

select{
	font-size: 17px;
}

input[type="submit"] {
	font-size: 16px;
	margin-top: 10px;
	background-color: rgb(255, 205, 140);
	padding: 5px 15px;
	border-radius: 15px;
	border: none;
}

input[type="submit"]:hover {
	background-color: rgb(255, 153, 51);
	cursor: pointer;
}

.seePwd{
	opacity: 0;
	width: 0;
}

.seePwdImg{
	width: 20px;
	height: 16px;
	margin-top: 15px;
}
</style>

</head>
<body>
	<div class="content">
		<h2>修改會員資料</h2>
		<h3>
			<a href="<%=request.getContextPath()%>/backend/member/select_page.jsp"><img src="<%=request.getContextPath()%>/resources/images/homepage.png" width="36" height="36" border="0">回主頁</a>
		</h3>

		<%--錯誤表列 --%>
		<c:if test="${not empty errorMsgs}">
			<div class="error">
				<font style="color: red">請修正以下錯誤:</font>
				<ul>
					<c:forEach var="message" items="${errorMsgs}">
						<li style="color: red">${message}</li>
					</c:forEach>
				</ul>
			</div>
		</c:if>

		<form action="<%=request.getContextPath()%>/member/member.do"
			method="post" name="form1">
			<p>會員編號: <%=memberVO.getMemberId() %></p>
			<p>
				<label>會員等級: 
					<select name="memberClassId" id="memberClassId">
						<option value="1" <%= (memberVO.getMemberClassId()==1)? "selected" : ""%>>1 (一般會員)</option>
						<option value="2" <%= (memberVO.getMemberClassId()==2)? "selected" : ""%>>2 (黃金會員)</option>
						<option value="3" <%= (memberVO.getMemberClassId()==3)? "selected" : ""%>>3 (白金會員)</option>
					</select>
				</label>
			</p>
			<p>
				<label>密碼: 
					<input type="password" name="memberPwd" id="memberPwd" value="<%=memberVO.getPassword()%>" placeholder="請輸入密碼">
				</label>
				<label>
					<input type="checkbox" class="seePwd"><img src="<%=request.getContextPath()%>/resources/images/eye.png" alt="檢視密碼圖案" class="seePwdImg">
				</label>
			</p>
			<p>
				<label>姓名: 
					<input type="text" name="memberName" id="memberName" value="<%=memberVO.getName()%>" placeholder="請輸入姓名">
				</label>
			</p>
			<p>
				<label>電話: 
					<input type="text" name="memberPhone" id="memberPhone" value="<%=memberVO.getPhone()%>" placeholder="請輸入電話">
				</label>
			</p>
			<p>
				<label>帳號狀態: <select name="memberStatus" id="memberStatus" >
						<option value="0" <%= (memberVO.getStatus()==0)? "selected" : ""%>>0 (啟用)</option>
						<option value="1" <%= (memberVO.getStatus()==1)? "selected" : ""%>>1 (停用)</option>
				</select>
				</label>
			</p>
			<p>
				<label>累積消費金額: <input type="text" name="memberSumPrice" id="memberSumPrice" value="<%=memberVO.getAccConsumption()%>" placeholder=""></label>
			</p>

			<input type="hidden" name="action" value="update"> 
			<input type="hidden" name="memberId" value="<%=memberVO.getMemberId()%>">
			<input type="submit" value="送出修改">
		</form>

	</div>


</body>
<script>
	let pwdInput = document.querySelector("#memberPwd");
	let seePwdBtn = document.querySelector(".seePwd");
	let seePwdImg = document.querySelector(".seePwdImg");
	seePwdBtn.addEventListener("click", function(){
		pwdInput.type = (pwdInput.type === "password")? "text": "password";
	})
	
</script>
</html>