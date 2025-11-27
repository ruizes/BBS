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

/**
 * 帖子版本的数据库访问实现类
 * @author 
 * @version 1.0
 */
public class PostVersionDaoImpl extends BaseHibernateDAO implements PostVersionDao {

	private static final Logger log = LoggerFactory.getLogger(PostVersionDaoImpl.class);
	// property constants
	public static final String TITLE = "title";
	public static final String CARD_CONTENT = "cardContent";
	public static final String VERSION_NUMBER = "versionNumber";

	@Override
	public void saveVersion(PostVersion postVersion) {
		log.debug("saving PostVersion instance");
		try {
			Session session = getSession();
			session.save(postVersion);
			Transaction transaction = session.beginTransaction();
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
	public List<PostVersion> getVersionsByPostId(int postId, int pageIndex, int pageSize) {
		log.debug("finding PostVersion instances by postId: " + postId);
		try {
			String queryString = "from PostVersion as model where model.post.id = ? order by model.versionNumber desc";
			Session session = getSession();
			Query queryObject = session.createQuery(queryString);
			queryObject.setParameter(0, postId);
			queryObject.setFirstResult((pageIndex - 1) * pageSize);
			queryObject.setMaxResults(pageSize);
			List<PostVersion> list = queryObject.list();
			session.flush();
			session.close();
			return list;
		} catch (RuntimeException re) {
			log.error("find by postId failed", re);
			throw re;
		}
	}

	@Override
	public PostVersion getLatestVersionByPostId(int postId) {
		log.debug("finding latest PostVersion instance by postId: " + postId);
		try {
			String queryString = "from PostVersion as model where model.post.id = ? order by model.versionNumber desc";
			Session session = getSession();
			Query queryObject = session.createQuery(queryString);
			queryObject.setParameter(0, postId);
			queryObject.setMaxResults(1);
			List<PostVersion> list = queryObject.list();
			session.flush();
			session.close();
			if (list != null && list.size() > 0) {
				return list.get(0);
			} else {
				return null;
			}
		} catch (RuntimeException re) {
			log.error("find latest version failed", re);
			throw re;
		}
	}

	@Override
	public int getVersionCountByPostId(int postId) {
		log.debug("getting PostVersion count by postId: " + postId);
		try {
			String queryString = "select count(*) from PostVersion as model where model.post.id = ?";
			Session session = getSession();
			Query queryObject = session.createQuery(queryString);
			queryObject.setParameter(0, postId);
			Long count = (Long) queryObject.uniqueResult();
			session.flush();
			session.close();
			return count.intValue();
		} catch (RuntimeException re) {
			log.error("get count failed", re);
			throw re;
		}
	}

}