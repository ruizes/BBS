<%@ page language="java" import="java.util.*, com.bbs.model.PostVersion" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>帖子版本列表</title>
<style type="text/css">
    .version-list {
        width: 80%;
        margin: 0 auto;
        border-collapse: collapse;
    }
    
    .version-list th, .version-list td {
        border: 1px solid #ddd;
        padding: 8px;
        text-align: left;
    }
    
    .version-list th {
        background-color: #f2f2f2;
        font-weight: bold;
    }
    
    .version-list tr:hover {
        background-color: #f5f5f5;
    }
    
    .restore-btn {
        background-color: #4CAF50;
        color: white;
        padding: 5px 10px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
    }
    
    .restore-btn:hover {
        background-color: #45a049;
    }
    
    .version-content {
        max-height: 100px;
        overflow-y: auto;
        word-break: break-all;
    }
</style>
</head>
<body>
    <jsp:include page="header.jsp"/>
    
    <h1 style="text-align: center;">帖子版本列表</h1>
    
    <table class="version-list">
        <tr>
            <th>版本号</th>
            <th>保存时间</th>
            <th>标题</th>
            <th>内容</th>
            <th>操作</th>
        </tr>
        
        <% 
            List<PostVersion> versions = (List<PostVersion>) request.getAttribute("versions");
            if (versions != null && versions.size() > 0) {
                for (PostVersion version : versions) {
        %>
                    <tr>
                        <td><%= version.getVersionNum() %></td>
                        <td><%= version.getTime() %></td>
                        <td><%= version.getTitle() %></td>
                        <td class="version-content"><%= version.getCardContent() %></td>
                        <td>
                            <form method="post" action="<%= path %>/restoreversion.action">
                                <input type="hidden" name="versionId" value="<%= version.getId() %>" />
                                <input type="submit" class="restore-btn" value="恢复此版本" />
                            </form>
                        </td>
                    </tr>
        <% 
                }
            } else {
        %>
                <tr>
                    <td colspan="5" style="text-align: center;">暂无版本记录</td>
                </tr>
        <% 
            }
        %>
    </table>
    
    <div style="text-align: center; margin-top: 20px;">
        <a href="javascript:history.back()">返回编辑页面</a>
    </div>
</body>
</html>