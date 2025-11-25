package com.bbs.daoImpl;

import java.util.List;

import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.bbs.dao.PostVersionDao;
import com.bbs.model.PostVersion;

public class PostVersionDaoImpl extends HibernateDaoSupport implements PostVersionDao {

    @Override
    public void savePostVersion(PostVersion postVersion) {
        getHibernateTemplate().save(postVersion);
    }

    @Override
    public PostVersion getPostVersionById(Integer id) {
        return getHibernateTemplate().get(PostVersion.class, id);
    }

    @Override
    public List<PostVersion> getPostVersionsByPostId(Integer postId) {
        String hql = "from PostVersion where post.id = ? order by saveDate desc";
        return getHibernateTemplate().find(hql, postId);
    }

    @Override
    public List<PostVersion> getDraftsByPostId(Integer postId) {
        String hql = "from PostVersion where post.id = ? and versionType = 0 order by saveDate desc";
        return getHibernateTemplate().find(hql, postId);
    }

    @Override
    public List<PostVersion> getFormalVersionsByPostId(Integer postId) {
        String hql = "from PostVersion where post.id = ? and versionType = 1 order by saveDate desc";
        return getHibernateTemplate().find(hql, postId);
    }

    @Override
    public void deletePostVersion(PostVersion postVersion) {
        getHibernateTemplate().delete(postVersion);
    }

}