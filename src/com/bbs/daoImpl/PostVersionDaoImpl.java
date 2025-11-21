package com.bbs.daoImpl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bbs.dao.PostVersionDao;
import com.bbs.hibernate.factory.BaseHibernateDAO;
import com.bbs.model.PostVersion;

public class PostVersionDaoImpl extends BaseHibernateDAO implements PostVersionDao {

	private static final Logger log = LoggerFactory.getLogger(PostVersionDaoImpl.class);

	@Override
	public void save(PostVersion postVersion) {
		log.debug("saving PostVersion instance");
		try {
			Session session = getSession();
			Transaction transaction = session.beginTransaction();
			session.save(postVersion);
			transaction.commit();
			session.flush();
			session.close();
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
			Session session = getSession();
			String sql = "from PostVersion pv where pv.post.id = ? order by pv.versionNum desc";
			Query query = session.createQuery(sql);
			query.setInteger(0, postId);
			List<PostVersion> versions = query.list();
			session.flush();
			session.close();
			return versions;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	@Override
	public PostVersion getVersionById(int versionId) {
		log.debug("getting PostVersion instance with id: " + versionId);
		try {
			Session session = getSession();
			PostVersion instance = (PostVersion) session.get("com.bbs.model.PostVersion", versionId);
			session.flush();
			session.close();
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	@Override
	public PostVersion getLatestVersionByPostId(int postId) {
		log.debug("getting latest PostVersion instance by postId: " + postId);
		try {
			Session session = getSession();
			String sql = "from PostVersion pv where pv.post.id = ? order by pv.versionNum desc";
			Query query = session.createQuery(sql);
			query.setInteger(0, postId);
			query.setMaxResults(1);
			List<PostVersion> versions = query.list();
			session.flush();
			session.close();
			if (versions != null && versions.size() > 0) {
				return versions.get(0);
			} else {
				return null;
			}
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	@Override
	public void deleteVersionsByPostId(int postId) {
		log.debug("deleting PostVersion instances by postId: " + postId);
		try {
			Session session = getSession();
			Transaction transaction = session.beginTransaction();
			String sql = "delete from PostVersion pv where pv.post.id = ?";
			Query query = session.createQuery(sql);
			query.setInteger(0, postId);
			query.executeUpdate();
			transaction.commit();
			session.flush();
			session.close();
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

}