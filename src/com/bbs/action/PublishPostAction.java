package com.bbs.action;

import java.sql.Timestamp;
import java.util.Date;

import com.bbs.model.DraftPost;
import com.bbs.model.MainForum;
import com.bbs.model.Post;
import com.bbs.model.PostVersion;
import com.bbs.model.SubForum;
import com.bbs.model.User;
import com.bbs.service.BlackListBiz;
import com.bbs.service.DraftPostBiz;
import com.bbs.service.PostBiz;
import com.bbs.service.PostVersionBiz;

public class PublishPostAction extends BaseAction{
	private String title;
	private String content;
	private int mainForum;
	private int subForum;
	private int postId;
	private String draftKey;
	
	private PostBiz postBiz;
	private DraftPostBiz draftPostBiz;
	private PostVersionBiz postVersionBiz;
	
	private BlackListBiz blackListBiz;
	
	
	public int getPostId() {
		return postId;
	}

	public void setPostId(int postId) {
		this.postId = postId;
	}

	public void setBlackListBiz(BlackListBiz blackListBiz) {
		this.blackListBiz = blackListBiz;
	}

	public void setPostBiz(PostBiz postBiz) {
		this.postBiz = postBiz;
	}

	public void setDraftPostBiz(DraftPostBiz draftPostBiz) {
		this.draftPostBiz = draftPostBiz;
	}

	public void setPostVersionBiz(PostVersionBiz postVersionBiz) {
		this.postVersionBiz = postVersionBiz;
	}

	public String getDraftKey() {
		return draftKey;
	}

	public void setDraftKey(String draftKey) {
		this.draftKey = draftKey;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setContent(String content) {
		this.content = content;
	}
	
	
	
	public void setMainForum(int mainForum) {
		this.mainForum = mainForum;
	}

	public void setSubForum(int subForum) {
		this.subForum = subForum;
	}

	@Override
	public String execute() throws Exception {
		
		int userId = (Integer) getSession().get("userId");
		int level = blackListBiz.getLevel(userId);
		if (level<=3&&level>0){
			this.addFieldError("limit", "您已被管理员限制发帖");
			return "publish";
		}
	
		Post post = new Post();
		post.setTitle(title);
		post.setCardContent(content);
		SubForum subFrom = new SubForum();
		subFrom.setId(subForum);
		MainForum main = new MainForum();
		main.setId(mainForum);
		subFrom.setMainForum(main);
		post.setSubForum(subFrom);
		User user  = new User();
		user.setId((Integer)getSession().get("userId"));
		post.setUser(user);
		post.setPostType(0);
		post.setReplyNum(0);
		post.setSendDate(new Timestamp(System.currentTimeMillis()));
		postBiz.pushlish(post);
		return SUCCESS;
	}
	
	public String commitEditor(){
		if (postId>0){
			// 保存帖子版本
			Post post = postBiz.getPostById(postId);
			PostVersion version = new PostVersion();
			version.setPost(post);
			version.setUser(post.getUser());
			version.setTitle(post.getTitle());
			version.setCardContent(post.getCardContent());
			version.setVersionDate(new Date());
			// 获取最新版本号
			int latestVersion = postVersionBiz.getVersionCountByPostId(postId) + 1;
			version.setVersionNumber(latestVersion);
			postVersionBiz.saveVersion(version);
			
			// 更新帖子内容
			postBiz.updatePost(postId,title,content,mainForum,subForum);
			getRequest().put("postId", postId);
			getRequest().put("page", 1);
		}
		return SUCCESS;
	}
	
	// 保存草稿
	public String saveDraft(){
		int userId = (Integer) getSession().get("userId");
		DraftPost draft = new DraftPost();
		
		// 如果有draftKey，说明是更新现有草稿
		if (draftKey != null && !draftKey.isEmpty()) {
			DraftPost existingDraft = draftPostBiz.getDraftByUserIdAndKey(userId, draftKey);
			if (existingDraft != null) {
				draft = existingDraft;
			}
		}
		
		// 设置草稿内容
		User user = new User();
		user.setId(userId);
		draft.setUser(user);
		draft.setTitle(title);
		draft.setCardContent(content);
		SubForum subFrom = new SubForum();
		subFrom.setId(subForum);
		MainForum main = new MainForum();
		main.setId(mainForum);
		subFrom.setMainForum(main);
		draft.setSubForum(subFrom);
		draft.setSaveDate(new Date());
		
		// 如果是新草稿，生成唯一的draftKey
		if (draftKey == null || draftKey.isEmpty()) {
			draftKey = "draft_" + userId + "_" + System.currentTimeMillis();
			draft.setDraftKey(draftKey);
		}
		
		// 保存或更新草稿
		if (draft.getId() == 0) {
			draftPostBiz.saveDraft(draft);
		} else {
			draftPostBiz.updateDraft(draft);
		}
		
		// 返回草稿Key给前端
		getRequest().put("draftKey", draftKey);
		return SUCCESS;
	}
	
	// 获取草稿列表
	public String getDraftList(){
		int userId = (Integer) getSession().get("userId");
		int page = Integer.parseInt(getRequest().getParameter("page"));
		int pageSize = 10;
		List<DraftPost> draftList = draftPostBiz.getDraftsByUserId(userId, page, pageSize);
		int totalCount = draftPostBiz.getDraftCountByUserId(userId);
		int totalPages = (totalCount + pageSize - 1) / pageSize;
		
		getRequest().put("draftList", draftList);
		getRequest().put("totalPages", totalPages);
		getRequest().put("currentPage", page);
		return "draftList";
	}
	
	// 删除草稿
	public String deleteDraft(){
		int draftId = Integer.parseInt(getRequest().getParameter("draftId"));
		draftPostBiz.deleteDraft(draftId);
		return SUCCESS;
	}
	
	// 获取帖子版本列表
	public String getVersionList(){
		int postId = Integer.parseInt(getRequest().getParameter("postId"));
		int page = Integer.parseInt(getRequest().getParameter("page"));
		int pageSize = 10;
		List<PostVersion> versionList = postVersionBiz.getVersionsByPostId(postId, page, pageSize);
		int totalCount = postVersionBiz.getVersionCountByPostId(postId);
		int totalPages = (totalCount + pageSize - 1) / pageSize;
		
		getRequest().put("versionList", versionList);
		getRequest().put("totalPages", totalPages);
		getRequest().put("currentPage", page);
		getRequest().put("postId", postId);
		return "versionList";
	}
	
	// 恢复帖子到指定版本
	public String restoreVersion(){
		int versionId = Integer.parseInt(getRequest().getParameter("versionId"));
		postVersionBiz.restorePostFromVersion(versionId);
		PostVersion version = postVersionBiz.getVersionById(versionId);
		getRequest().put("postId", version.getPost().getId());
		getRequest().put("page", 1);
		return SUCCESS;
	}
	
	// 编辑历史版本
	public String editVersion(){
		int versionId = Integer.parseInt(getRequest().getParameter("versionId"));
		PostVersion version = postVersionBiz.getVersionById(versionId);
		getRequest().put("version", version);
		getRequest().put("postId", version.getPost().getId());
		return "editVersion";
	}
	
	// 保存编辑后的历史版本
	public String saveEditedVersion(){
		int versionId = Integer.parseInt(getRequest().getParameter("versionId"));
		postVersionBiz.editVersion(versionId, title, content);
		PostVersion version = postVersionBiz.getVersionById(versionId);
		getRequest().put("postId", version.getPost().getId());
		getRequest().put("page", 1);
		return SUCCESS;
	}
	
	
	

}
