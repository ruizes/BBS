package com.bbs.action;

import java.io.PrintWriter;

import com.bbs.service.PostVersionBiz;
import com.opensymphony.xwork2.ActionSupport;

public class SaveDraftAction extends ActionSupport {

    private int postId;
    private String title;
    private String content;
    private String versionDesc;
    private PostVersionBiz postVersionBiz;

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setVersionDesc(String versionDesc) {
        this.versionDesc = versionDesc;
    }

    public void setPostVersionBiz(PostVersionBiz postVersionBiz) {
        this.postVersionBiz = postVersionBiz;
    }

    public String execute() throws Exception {
        // 获取当前登录用户的ID
        Integer userId = (Integer) getSession().get("userId");
        if (userId == null) {
            // 用户未登录，返回错误信息
            PrintWriter out = getResponse().getWriter();
            out.print("{\"success\":false,\"message\":\"用户未登录\"}");
            out.flush();
            out.close();
            return null;
        }

        try {
            // 保存草稿
            postVersionBiz.saveDraft(postId, userId, title, content, versionDesc);
            // 返回成功信息
            PrintWriter out = getResponse().getWriter();
            out.print("{\"success\":true,\"message\":\"草稿保存成功\"}");
            out.flush();
            out.close();
        } catch (Exception e) {
            // 返回错误信息
            PrintWriter out = getResponse().getWriter();
            out.print("{\"success\":false,\"message\":\"草稿保存失败：\" + e.getMessage()}");
            out.flush();
            out.close();
        }

        return null;
    }

}