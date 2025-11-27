package com.bbs.service;

import java.util.List;

import com.bbs.dao.PostVersionDao;
import com.bbs.model.Post;
import com.bbs.model.PostVersion;

public interface PostVersionBiz {

	public abstract void setPostVersionDao(PostVersionDao postVersionDao);
	
	/**
	 * 保存帖子版本
	 * @param post 帖子对象
	 * @param user 操作用户
	 */
	public abstract void savePostVersion(Post post);
	
	/**
	 * 根据ID获取帖子版本
	 * @param versionId 版本ID
	 * @return 帖子版本对象
	 */
	public abstract PostVersion getVersionById(int versionId);
	
	/**
	 * 根据帖子ID获取版本列表
	 * @param postId 帖子ID
	 * @param pageIndex 页码
	 * @param pageSize 页面大小
	 * @return 版本列表
	 */
	public abstract List<PostVersion> getVersionsByPostId(int postId, int pageIndex, int pageSize);
	
	/**
	 * 获取帖子的最新版本
	 * @param postId 帖子ID
	 * @return 最新版本对象
	 */
	public abstract PostVersion getLatestVersionByPostId(int postId);
	
	/**
	 * 获取帖子版本总数
	 * @param postId 帖子ID
	 * @return 版本总数
	 */
	public abstract int getVersionCountByPostId(int postId);
	
	/**
	 * 恢复帖子到指定版本
	 * @param versionId 版本ID
	 * @return 恢复后的帖子对象
	 */
	public abstract Post restorePostFromVersion(int versionId);
	
	/**
	 * 编辑历史版本并保存为新版本
	 * @param versionId 版本ID
	 * @param newTitle 新标题
	 * @param newContent 新内容
	 * @return 编辑后的帖子对象
	 */
	public abstract Post editVersion(int versionId, String newTitle, String newContent);

}