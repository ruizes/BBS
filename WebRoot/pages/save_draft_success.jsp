<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>保存草稿成功</title>
<link rel="stylesheet" type="text/css" href="../css/style.css">
<script type="text/javascript" src="../js/jquery-1.8.3.min.js"></script>
<script type="text/javascript">
	$(function() {
		// 3秒后自动跳转到草稿列表
		setTimeout(function() {
			window.location.href = "getDraftList.action?page=1";
		}, 3000);
	});
</script>
</head>
<body>
	<jsp:include page="header.jsp" />
	<div class="container">
		<div class="message-success">
			<h2>草稿保存成功！</h2>
			<p>您的草稿已成功保存，3秒后将自动跳转到草稿列表页面。</p>
			<p><a href="getDraftList.action?page=1">立即前往草稿列表</a></p>
			<p><a href="publish.action">继续编辑</a></p>
		</div>
	</div>
	<jsp:include page="bottom.jsp" />
</body>
</html>