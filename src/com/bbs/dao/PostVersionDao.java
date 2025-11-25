package com.bbs.dao;

import java.util.List;

import com.bbs.model.PostVersion;

public interface PostVersionDao {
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
}