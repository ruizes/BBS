package com.bbs.dao;

import java.util.List;

import com.bbs.model.DraftPost;

/**
 * 草稿帖子的数据库访问接口
 * @author 
 * @version 1.0
 */
public interface DraftPostDao {
	
	/**
	 * 保存草稿帖子
	 * @param draftPost 草稿帖子对象
	 */
	public void saveDraft(DraftPost draftPost);
	
	/**
	 * 更新草稿帖子
	 * @param draftPost 草稿帖子对象
	 */
	public void updateDraft(DraftPost draftPost);
	
	/**
	 * 根据ID获取草稿帖子
	 * @param draftId 草稿ID
	 * @return 草稿帖子对象
	 */
	public DraftPost getDraftById(int draftId);
	
	/**
	 * 根据用户ID获取草稿列表
	 * @param userId 用户ID
	 * @param pageIndex 页码
	 * @param pageSize 页面大小
	 * @return 草稿列表
	 */
	public List<DraftPost> getDraftsByUserId(int userId, int pageIndex, int pageSize);
	
	/**
	 * 根据用户ID和草稿Key获取草稿
	 * @param userId 用户ID
	 * @param draftKey 草稿Key
	 * @return 草稿帖子对象
	 */
	public DraftPost getDraftByUserIdAndKey(int userId, String draftKey);
	
	/**
	 * 删除草稿帖子
	 * @param draftId 草稿ID
	 */
	public void deleteDraft(int draftId);
	
	/**
	 * 获取用户草稿总数
	 * @param userId 用户ID
	 * @return 草稿总数
	 */
	public int getDraftCountByUserId(int userId);

}