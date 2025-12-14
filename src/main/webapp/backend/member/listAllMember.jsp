<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.member.model.*"%>
<%@ page import="java.util.*"%>
<%--本頁練習用EL寫法取值 --%>

<%
	MemberService memberSvc = new MemberService();
	List<MemberVO> list = memberSvc.getAll();
	pageContext.setAttribute("list", list);
%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>所有會員資料</title>
<link rel="stylesheet" href="">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link
	href="https://fonts.googleapis.com/css2?family=Dancing+Script:wght@400..700&family=LXGW+WenKai+Mono+TC&display=swap"
	rel="stylesheet">
	
<style>
.content {
	width: 80vw;
	height: 80vh;
	margin: 5vh auto;
	border: 3px solid #7d7575;
	border-radius: 20px;
	padding: 30px 50px;
	box-shadow: 5px 5px 30px rgba(0, 0, 0, 0.3);
	background-color: white;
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

.mark {
	color: red;
}

table{
	margin-bottom: 10px;
}

table, th, td {
	border: 1px solid black;
	border-collapse: collapse; /* 合併相鄰的邊框 */
	text-align: center;
	padding: 8px;
}

td{
	white-space: nowrap;
}

input[type="submit"] {
	margin-left: 10px;
	font-size: 14px;
	background-color: rgb(255, 205, 140);
	padding: 5px 15px;
	border-radius: 15px;
	border: none;
}

input[type="submit"]:hover {
	background-color: rgb(255, 153, 51);
	cursor: pointer;
}
</style>
</head>

<body>
	<div class="content">
		<h2>會員資料一覽表</h2>
		<h3>(本頁練習用 EL 寫法取值)</h3>
		<h3>
			<a href="<%=request.getContextPath()%>/backend/member/select_page.jsp"><img src="<%=request.getContextPath()%>/resources/images/homepage.png" width="36" height="36" border="0">回主頁</a>
		</h3>
		
		<table>
			<tr>
				<th>會員編號</th>
				<th>會員等級編號</th>
				<th>帳號(信箱)</th>
				<th>密碼</th>
				<th>姓名</th>
				<th>電話</th>
				<th>生日</th>
				<th>帳號狀態</th>
				<th>註冊時間</th>
				<th>累積消費金額</th>
				<th>修改</th>
				<th>刪除</th>
			</tr>
			
			<%@ include file="page1.file" %>
			<c:forEach var="memberVO" items="${list}" begin="<%=pageIndex%>" end="<%=pageIndex+rowsPerPage-1%>">
			
				<tr>
					<td>${memberVO.memberId}</td>
					<td>${memberVO.memberClassId}</td>
					<td>${memberVO.email}</td>
					<td>${memberVO.password}</td>
					<td>${memberVO.name}</td>
					<td>${memberVO.phone}</td>
					<td>${memberVO.birthdate}</td>
					<td>${memberVO.status}</td>
					<td>${memberVO.createTime}</td>
					<td>${memberVO.accConsumption}</td>
					<td>
						<form action="<%=request.getContextPath()%>/member/member.do" method="post">
							<input type="submit" value="修改">
							<input type="hidden" name="memberId" value="${memberVO.memberId}">
							<input type="hidden" name="action" value="getOne_For_Update">
						</form>
					</td>
					<td>
						<form action="<%=request.getContextPath()%>/member/member.do" method="post">
							<input type="submit" value="刪除">
							<input type="hidden" name="memberId" value="${memberVO.memberId}">
							<input type="hidden" name="action" value="delete">
						</form>
					</td>
				</tr>
			</c:forEach>
		</table>
		<%@ include file="page2.file" %>
		

	</div>

</body>
</html>