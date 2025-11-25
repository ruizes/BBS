package com.bbs.service;

import java.util.List;

import com.bbs.model.PostVersion;

public interface PostVersionBiz {
    /**
     * 保存帖子版本
     * @param postVersion
     */
    void savePostVersion(PostVersion postVersion);
    
    /**
     * 根据ID获取帖子版本
     * @param id
     * @return
     */
    PostVersion getPostVersionById(Integer id);
    
    /**
     * 根据帖子ID获取所有版本
     * @param postId
     * @return
     */
    List<PostVersion> getPostVersionsByPostId(Integer postId);
    
    /**
     * 根据帖子ID获取所有草稿版本
     * @param postId
     * @return
     */
    List<PostVersion> getDraftsByPostId(Integer postId);
    
    /**
     * 根据帖子ID获取所有正式版本
     * @param postId
     * @return
     */
    List<PostVersion> getFormalVersionsByPostId(Integer postId);
    
    /**
     * 删除帖子版本
     * @param postVersion
     */
    void deletePostVersion(PostVersion postVersion);
    
    /**
     * 保存草稿
     * @param postId
     * @param userId
     * @param title
     * @param content
     * @param versionDesc
     */
    void saveDraft(Integer postId, Integer userId, String title, String content, String versionDesc);
    
    /**
     * 保存正式版本
     * @param postId
     * @param userId
     * @param title
     * @param content
     * @param versionDesc
     */
    void saveFormalVersion(Integer postId, Integer userId, String title, String content, String versionDesc);
    
    /**
     * 恢复到指定版本
     * @param versionId
     * @return
     */
    PostVersion restoreToVersion(Integer versionId);
}