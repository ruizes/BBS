package com.bbs.service;

import java.util.List;

import com.bbs.dao.DraftPostDao;
import com.bbs.model.DraftPost;

public interface DraftPostBiz {

	public abstract void setDraftPostDao(DraftPostDao draftPostDao);
	
	/**
	 * 保存或更新草稿帖子
	 * @param draftPost 草稿帖子对象
	 */
	public abstract void saveOrUpdateDraft(DraftPost draftPost);
	
	/**
	 * 根据ID获取草稿帖子
	 * @param draftId 草稿ID
	 * @return 草稿帖子对象
	 */
	public abstract DraftPost getDraftById(int draftId);
	
	/**
	 * 根据用户ID获取草稿列表
	 * @param userId 用户ID
	 * @param pageIndex 页码
	 * @param pageSize 页面大小
	 * @return 草稿列表
	 */
	public abstract List<DraftPost> getDraftsByUserId(int userId, int pageIndex, int pageSize);
	
	/**
	 * 根据用户ID和草稿Key获取草稿
	 * @param userId 用户ID
	 * @param draftKey 草稿Key
	 * @return 草稿帖子对象
	 */
	public abstract DraftPost getDraftByUserIdAndKey(int userId, String draftKey);
	
	/**
	 * 删除草稿帖子
	 * @param draftId 草稿ID
	 */
	public abstract void deleteDraft(int draftId);
	
	/**
	 * 获取用户草稿总数
	 * @param userId 用户ID
	 * @return 草稿总数
	 */
	public abstract int getDraftCountByUserId(int userId);

}