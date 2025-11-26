<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>帖子版本历史</title>
<link rel="stylesheet" type="text/css" href="../css/style.css">
<script type="text/javascript" src="../js/jquery-1.8.3.min.js"></script>
<script type="text/javascript">
	$(function() {
		// 恢复版本确认
		$(".restoreVersion").click(function() {
			if (confirm("确定要恢复到这个版本吗？当前版本将被保存为历史版本。")) {
				var versionId = $(this).attr("data-versionId");
				window.location.href = "restoreVersion.action?versionId=" + versionId;
			}
			return false;
		});
		
		// 编辑版本
		$(".editVersion").click(function() {
			var versionId = $(this).attr("data-versionId");
			window.location.href = "editVersion.action?versionId=" + versionId;
			return false;
		});
	});
</script>
</head>
<body>
	<jsp:include page="header.jsp" />
	<div class="container">
		<h2>帖子版本历史</h2>
		<a href="postDetail.action?postId=${postId}" class="btn-back">返回帖子详情</a>
		<table class="version-table">
			<thead>
				<tr>
					<th>版本号</th>
					<th>修改时间</th>
					<th>操作</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${versionList}" var="version">
					<tr>
						<td>版本 ${version.versionNumber}</td>
						<td>${version.versionDate}</td>
						<td>
						<a href="#" class="btn-restore restoreVersion" data-versionId="${version.id}">恢复</a>
						<a href="#" class="btn-edit editVersion" data-versionId="${version.id}">编辑</a>
					</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		
		<!-- 分页 -->
		<div class="pagination">
			<c:if test="${currentPage > 1}">
				<a href="getVersionList.action?postId=${postId}&page=${currentPage - 1}">&lt; 上一页</a>
			</c:if>
			<c:forEach begin="1" end="${totalPages}" var="i">
				<c:choose>
					<c:when test="${i == currentPage}">
						<span class="current">${i}</span>
					</c:when>
					<c:otherwise>
						<a href="getVersionList.action?postId=${postId}&page=${i}">${i}</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${currentPage < totalPages}">
				<a href="getVersionList.action?postId=${postId}&page=${currentPage + 1}">下一页 &gt;</a>
			</c:if>
		</div>
	</div>
	<jsp:include page="bottom.jsp" />
</body>
</html>