<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>我的草稿</title>
<link rel="stylesheet" type="text/css" href="../css/style.css">
<script type="text/javascript" src="../js/jquery-1.8.3.min.js"></script>
<script type="text/javascript">
	$(function() {
		// 删除草稿确认
		$(".deleteDraft").click(function() {
			if (confirm("确定要删除这个草稿吗？")) {
				var draftId = $(this).attr("data-draftId");
				window.location.href = "deleteDraft.action?draftId=" + draftId;
			}
			return false;
		});
	});
</script>
</head>
<body>
	<jsp:include page="header.jsp" />
	<div class="container">
		<h2>我的草稿</h2>
		<table class="draft-table">
			<thead>
				<tr>
					<th>标题</th>
					<th>保存时间</th>
					<th>操作</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${draftList}" var="draft">
					<tr>
						<td><a href="publish.action?draftKey=${draft.draftKey}&title=${draft.title}&content=${draft.cardContent}&mainForum=${draft.subForum.mainForum.id}&subForum=${draft.subForum.id}">${draft.title}</a></td>
						<td>${draft.saveDate}</td>
						<td>
							<a href="publish.action?draftKey=${draft.draftKey}&title=${draft.title}&content=${draft.cardContent}&mainForum=${draft.subForum.mainForum.id}&subForum=${draft.subForum.id}" class="btn-edit">编辑</a>
							<a href="#" class="btn-delete deleteDraft" data-draftId="${draft.id}">删除</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		
		<!-- 分页 -->
		<div class="pagination">
			<c:if test="${currentPage > 1}">
				<a href="getDraftList.action?page=${currentPage - 1}">&lt; 上一页</a>
			</c:if>
			<c:forEach begin="1" end="${totalPages}" var="i">
				<c:choose>
					<c:when test="${i == currentPage}">
						<span class="current">${i}</span>
					</c:when>
					<c:otherwise>
						<a href="getDraftList.action?page=${i}">${i}</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>
			<c:if test="${currentPage < totalPages}">
				<a href="getDraftList.action?page=${currentPage + 1}">下一页 &gt;</a>
			</c:if>
		</div>
	</div>
	<jsp:include page="bottom.jsp" />
</body>
</html>