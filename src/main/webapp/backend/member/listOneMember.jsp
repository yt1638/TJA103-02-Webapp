<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.member.model.*"%>
<%-- 本頁練習採用 Script 寫法取值 --%>

<%
	MemberVO memberVO = (MemberVO) request.getAttribute("memberVO");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>單筆會員資料</title>
<link rel="stylesheet" href="">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link
	href="https://fonts.googleapis.com/css2?family=Dancing+Script:wght@400..700&family=LXGW+WenKai+Mono+TC&display=swap"
	rel="stylesheet">
<style>
.content {
	width: 75vw;
	height: 70vh;
	margin: 10vh auto;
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

table, th, td {
	border: 1px solid black;
	border-collapse: collapse; /* 合併相鄰的邊框 */
	text-align: center;
	padding: 8px;
}
td{
	white-space: nowrap;
}
</style>

</head>
<body>
	<div class="content">
		<h2>單筆會員資料表</h2>
		<h3>(本頁練習用 Script 寫法取值)</h3>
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
			</tr>
			<tr>
				<td><%=memberVO.getMemberId()%></td>
				<td><%=memberVO.getMemberClassId() %></td>
				<td><%=memberVO.getEmail()%></td>
				<td><%=memberVO.getPassword()%></td>
				<td><%=memberVO.getName()%></td>
				<td><%=memberVO.getPhone()%></td>
				<td><%=memberVO.getBirthdate()%></td>
				<td><%=memberVO.getStatus()%></td>
				<td><%=memberVO.getCreateTime()%></td>
				<td><%=memberVO.getAccConsumption()%></td>
			</tr>
		</table>

	</div>

</body>
</html>