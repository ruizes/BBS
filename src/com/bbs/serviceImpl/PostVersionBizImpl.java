package com.bbs.serviceImpl;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.bbs.dao.PostDao;
import com.bbs.dao.PostVersionDao;
import com.bbs.dao.UserDao;
import com.bbs.model.Post;
import com.bbs.model.PostVersion;
import com.bbs.model.User;
import com.bbs.service.PostVersionBiz;

public class PostVersionBizImpl implements PostVersionBiz {

    private PostVersionDao postVersionDao;
    private PostDao postDao;
    private UserDao userDao;

    public void setPostVersionDao(PostVersionDao postVersionDao) {
        this.postVersionDao = postVersionDao;
    }

    public void setPostDao(PostDao postDao) {
        this.postDao = postDao;
    }

    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void savePostVersion(PostVersion postVersion) {
        postVersionDao.savePostVersion(postVersion);
    }

    @Override
    public PostVersion getPostVersionById(Integer id) {
        return postVersionDao.getPostVersionById(id);
    }

    @Override
    public List<PostVersion> getPostVersionsByPostId(Integer postId) {
        return postVersionDao.getPostVersionsByPostId(postId);
    }

    @Override
    public List<PostVersion> getDraftsByPostId(Integer postId) {
        return postVersionDao.getDraftsByPostId(postId);
    }

    @Override
    public List<PostVersion> getFormalVersionsByPostId(Integer postId) {
        return postVersionDao.getFormalVersionsByPostId(postId);
    }

    @Override
    public void deletePostVersion(PostVersion postVersion) {
        postVersionDao.deletePostVersion(postVersion);
    }

    @Override
    public void saveDraft(Integer postId, Integer userId, String title, String content, String versionDesc) {
        Post post = postDao.findById(postId);
        User user = userDao.findById(userId);
        PostVersion postVersion = new PostVersion(post, user, title, content, new Timestamp(new Date().getTime()), 0, versionDesc);
        postVersionDao.savePostVersion(postVersion);
    }

    @Override
    public void saveFormalVersion(Integer postId, Integer userId, String title, String content, String versionDesc) {
        Post post = postDao.findById(postId);
        User user = userDao.findById(userId);
        PostVersion postVersion = new PostVersion(post, user, title, content, new Timestamp(new Date().getTime()), 1, versionDesc);
        postVersionDao.savePostVersion(postVersion);
        // 更新帖子的当前内容
        post.setTitle(title);
        post.setCardContent(content);
        postDao.update(post);
    }

    @Override
    public PostVersion restoreToVersion(Integer versionId) {
        PostVersion version = postVersionDao.getPostVersionById(versionId);
        if (version != null) {
            Post post = version.getPost();
            // 更新帖子的当前内容为指定版本的内容
            post.setTitle(version.getTitle());
            post.setCardContent(version.getCardContent());
            postDao.update(post);
            // 保存一个新的正式版本，记录恢复操作
            saveFormalVersion(post.getId(), version.getUser().getId(), version.getTitle(), version.getCardContent(), "恢复到版本 " + version.getId());
        }
        return version;
    }

}