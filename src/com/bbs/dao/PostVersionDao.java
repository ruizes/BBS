package com.bbs.dao;

import java.util.List;

import com.bbs.model.PostVersion;

public interface PostVersionDao {

	/**
	 * 保存帖子版本
	 * @param postVersion 帖子版本对象
	 */
	public abstract void save(PostVersion postVersion);

	/**
	 * 根据帖子ID获取所有版本
	 * @param postId 帖子ID
	 * @return 帖子版本列表
	 */
	public abstract List<PostVersion> getVersionsByPostId(int postId);

	/**
	 * 根据ID获取帖子版本
	 * @param versionId 版本ID
	 * @return 帖子版本对象
	 */
	public abstract PostVersion getVersionById(int versionId);

	/**
	 * 获取帖子的最新版本
	 * @param postId 帖子ID
	 * @return 最新的帖子版本对象
	 */
	public abstract PostVersion getLatestVersionByPostId(int postId);

	/**
	 * 删除帖子的所有版本
	 * @param postId 帖子ID
	 */
	public abstract void deleteVersionsByPostId(int postId);

}