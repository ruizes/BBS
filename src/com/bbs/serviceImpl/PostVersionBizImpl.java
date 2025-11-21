package com.bbs.serviceImpl;

import java.sql.Timestamp;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bbs.dao.PostDao;
import com.bbs.dao.PostVersionDao;
import com.bbs.model.Post;
import com.bbs.model.PostVersion;
import com.bbs.service.PostVersionBiz;

public class PostVersionBizImpl implements PostVersionBiz {

	private static final Logger log = LoggerFactory.getLogger(PostVersionBizImpl.class);

	private PostVersionDao postVersionDao;
	private PostDao postDao;

	// setter methods for dependency injection
	public void setPostVersionDao(PostVersionDao postVersionDao) {
		this.postVersionDao = postVersionDao;
	}

	public void setPostDao(PostDao postDao) {
		this.postDao = postDao;
	}

	@Override
	public void saveVersion(PostVersion postVersion) {
		log.debug("saving PostVersion instance");
		try {
			postVersionDao.save(postVersion);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	@Override
	public List<PostVersion> getVersionsByPostId(int postId) {
		log.debug("getting PostVersion instances by postId: " + postId);
		try {
			return postVersionDao.getVersionsByPostId(postId);
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	@Override
	public PostVersion getVersionById(int versionId) {
		log.debug("getting PostVersion instance with id: " + versionId);
		try {
			return postVersionDao.getVersionById(versionId);
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	@Override
	public PostVersion getLatestVersionByPostId(int postId) {
		log.debug("getting latest PostVersion instance by postId: " + postId);
		try {
			return postVersionDao.getLatestVersionByPostId(postId);
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	@Override
	public void deleteVersionsByPostId(int postId) {
		log.debug("deleting PostVersion instances by postId: " + postId);
		try {
			postVersionDao.deleteVersionsByPostId(postId);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	@Override
	public void saveDraft(int postId, String title, String content) {
		log.debug("saving draft for postId: " + postId);
		try {
			Post post = postDao.getPostById(postId);
			if (post == null) {
				log.error("Post not found with id: " + postId);
				throw new RuntimeException("Post not found with id: " + postId);
			}

			// 获取当前最大版本号
			List<PostVersion> versions = postVersionDao.getVersionsByPostId(postId);
			int maxVersion = 0;
			if (versions != null && versions.size() > 0) {
				maxVersion = versions.get(0).getVersionNum();
			}

			// 创建新版本
			PostVersion newVersion = new PostVersion();
			newVersion.setPost(post);
			newVersion.setTitle(title);
			newVersion.setCardContent(content);
			newVersion.setSaveDate(new Timestamp(System.currentTimeMillis()));
			newVersion.setVersionNum(maxVersion + 1);

			// 保存版本
			postVersionDao.save(newVersion);

			// 更新帖子的最后编辑时间
			post.setSendDate(newVersion.getSaveDate());
			postDao.updatePost(post);

			log.debug("save draft successful, version: " + newVersion.getVersionNum());
		} catch (RuntimeException re) {
			log.error("save draft failed", re);
			throw re;
		}
	}

}