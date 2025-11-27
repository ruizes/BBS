package com.bbs.serviceImpl;

import java.sql.Timestamp;
import java.util.List;

import com.bbs.dao.PostDao;
import com.bbs.dao.PostVersionDao;
import com.bbs.model.Post;
import com.bbs.model.PostVersion;
import com.bbs.service.PostVersionBiz;

/**
 * 帖子版本的业务逻辑实现类
 * @author 
 * @version 1.0
 */
public class PostVersionBizImpl implements PostVersionBiz {

	private PostVersionDao postVersionDao;
	private PostDao postDao;

	public void setPostDao(PostDao postDao) {
		this.postDao = postDao;
	}

	@Override
	public void setPostVersionDao(PostVersionDao postVersionDao) {
		this.postVersionDao = postVersionDao;
	}

	@Override
	public void savePostVersion(Post post) {
		// 获取当前帖子的最新版本
		PostVersion latestVersion = postVersionDao.getLatestVersionByPostId(post.getId());
		int nextVersionNumber = 1;
		if (latestVersion != null) {
			nextVersionNumber = latestVersion.getVersionNumber() + 1;
		}
		
		// 创建新版本
		PostVersion newVersion = new PostVersion();
		newVersion.setPost(post);
		newVersion.setUser(post.getUser());
		newVersion.setTitle(post.getTitle());
		newVersion.setCardContent(post.getCardContent());
		newVersion.setVersionDate(new Timestamp(System.currentTimeMillis()));
		newVersion.setVersionNumber(nextVersionNumber);
		
		// 保存新版本
		postVersionDao.saveVersion(newVersion);
	}

	@Override
	public PostVersion getVersionById(int versionId) {
		return postVersionDao.getVersionById(versionId);
	}

	@Override
	public List<PostVersion> getVersionsByPostId(int postId, int pageIndex, int pageSize) {
		return postVersionDao.getVersionsByPostId(postId, pageIndex, pageSize);
	}

	@Override
	public PostVersion getLatestVersionByPostId(int postId) {
		return postVersionDao.getLatestVersionByPostId(postId);
	}

	@Override
	public int getVersionCountByPostId(int postId) {
		return postVersionDao.getVersionCountByPostId(postId);
	}

	@Override
	public Post restorePostFromVersion(int versionId) {
		// 获取指定版本
		PostVersion version = postVersionDao.getVersionById(versionId);
		if (version == null) {
			return null;
		}
		
		// 获取当前帖子
		Post post = postDao.getPostById(version.getPost().getId());
		if (post == null) {
			return null;
		}
		
		// 保存当前版本作为历史版本
		savePostVersion(post);
		
		// 恢复帖子内容
		post.setTitle(version.getTitle());
		post.setCardContent(version.getCardContent());
		
		// 更新帖子
		postDao.updatePost(post);
		
		return post;
	}
	
	@Override
	public Post editVersion(int versionId, String newTitle, String newContent) {
		// 获取指定版本
		PostVersion version = postVersionDao.getVersionById(versionId);
		if (version == null) {
			return null;
		}
		
		// 获取当前帖子
		Post post = postDao.getPostById(version.getPost().getId());
		if (post == null) {
			return null;
		}
		
		// 保存当前版本作为历史版本
		savePostVersion(post);
		
		// 更新帖子内容
		post.setTitle(newTitle);
		post.setCardContent(newContent);
		
		// 更新帖子
		postDao.updatePost(post);
		
		return post;
	}

}