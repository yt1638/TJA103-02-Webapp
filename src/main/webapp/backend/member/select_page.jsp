<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link
	href="https://fonts.googleapis.com/css2?family=Dancing+Script:wght@400..700&family=LXGW+WenKai+Mono+TC&display=swap"
	rel="stylesheet">
	
<style>

.content {
	width: 65vw;
	height: 85vh;
	margin: 3vh auto;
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
	font-size: 48px;
	font-family: "Dancing Script", "LXGW WenKai Mono TC", sans-serif;
	background: linear-gradient(0deg, rgba(255, 242, 129, 0.772) 0%,
		rgb(255, 0, 0) 100%);
	-webkit-background-clip: text;
	-moz-background-clip: text;
	background-clip: text;
	color: transparent;
	margin-bottom: 30px;
}

li {
	display: flex;
	align-items: center;
	list-style: none;
	font-size: 18px;
	margin: 3px 0;
}

li::before {
	content: "■";
	margin-right: 8px;
	font-size: 20px;
}

li p {
	margin: 0 10px 0 0;
	white-space: nowrap;
}

li form {
	display: flex;
	align-items: center;
	margin: 10px;
}

li input, select {
	font-size: 16px;
}

li input[type="submit"] {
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
		<h2>Home Page</h2>
		<h3>查詢會員資料:</h3>
		
		<%--錯誤表列 --%>
		<c:if test="${not empty errorMsgs}">
			<div class="error">
				<font style="color:red">請修正以下錯誤:</font>
				<ul>
					<c:forEach var="message" items="${errorMsgs}">
						<li style= "color:red">${message}</li>
					</c:forEach>
				</ul>
			</div>
		</c:if>
		
		<ul>
			<li><a href="<%=request.getContextPath()%>/backend/member/listAllMember.jsp">會員資料一覽表</a></li>
			<li>
				<p>輸入會員編號:</p>
				<form action="<%=request.getContextPath()%>/member/member.do" method="post">
					<input type="text" name="memberId" id="memberId"> 
					<input type="hidden" name="action" value="getOne_For_Display">
					<input type="submit" value="查詢">	
				</form>
			</li>
			
			<jsp:useBean id="memberSvc" scope="page" class="com.member.model.MemberService" />
			
			<li>
				<p>選擇會員編號:</p>
				<form action="<%=request.getContextPath()%>/member/member.do" method="post">
					<select name="memberId" id="memberId">
						<c:forEach var="memberVO" items="${memberSvc.all}">
							<option value="${memberVO.memberId}">${memberVO.memberId}</option>
						</c:forEach>
					</select> 
					<input type="hidden" name="action" value="getOne_For_Display">
					<input type="submit" value="查詢">
				</form>
			</li>
			
			<li>
				<p>選擇會員姓名:</p>
				<form action="<%=request.getContextPath()%>/member/member.do" method="post">
					<select name="memberId" id="memberId">
						<c:forEach var="memberVO" items="${memberSvc.all}">
							<option value="${memberVO.memberId}">${memberVO.name}</option>
						</c:forEach>
					</select>
					<input type="hidden" name="action" value="getOne_For_Display"> 
					<input type="submit" value="查詢">
				</form>
			</li>
		</ul>
		<br>
		<h3>新增會員資料</h3>
		<ul>
			<li><a href="<%=request.getContextPath()%>/backend/member/addMember.jsp">新增一筆會員資料</a></li>
		</ul>
	</div>

</body>
</html>