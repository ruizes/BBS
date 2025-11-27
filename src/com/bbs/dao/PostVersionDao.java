package com.bbs.dao;

import java.util.List;

import com.bbs.model.PostVersion;

/**
 * 帖子版本的数据库访问接口
 * @author 
 * @version 1.0
 */
public interface PostVersionDao {
	
	/**
	 * 保存帖子版本
	 * @param postVersion 帖子版本对象
	 */
	public void saveVersion(PostVersion postVersion);
	
	/**
	 * 根据ID获取帖子版本
	 * @param versionId 版本ID
	 * @return 帖子版本对象
	 */
	public PostVersion getVersionById(int versionId);
	
	/**
	 * 根据帖子ID获取版本列表
	 * @param postId 帖子ID
	 * @param pageIndex 页码
	 * @param pageSize 页面大小
	 * @return 版本列表
	 */
	public List<PostVersion> getVersionsByPostId(int postId, int pageIndex, int pageSize);
	
	/**
	 * 获取帖子的最新版本
	 * @param postId 帖子ID
	 * @return 最新版本对象
	 */
	public PostVersion getLatestVersionByPostId(int postId);
	
	/**
	 * 获取帖子版本总数
	 * @param postId 帖子ID
	 * @return 版本总数
	 */
	public int getVersionCountByPostId(int postId);

}