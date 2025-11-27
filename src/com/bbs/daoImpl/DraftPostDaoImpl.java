package com.bbs.daoImpl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bbs.dao.DraftPostDao;
import com.bbs.hibernate.factory.BaseHibernateDAO;
import com.bbs.model.DraftPost;

/**
 * 草稿帖子的数据库访问实现类
 * @author 
 * @version 1.0
 */
public class DraftPostDaoImpl extends BaseHibernateDAO implements DraftPostDao {

	private static final Logger log = LoggerFactory.getLogger(DraftPostDaoImpl.class);
	// property constants
	public static final String TITLE = "title";
	public static final String CARD_CONTENT = "cardContent";
	public static final String DRAFT_KEY = "draftKey";

	@Override
	public void saveDraft(DraftPost draftPost) {
		log.debug("saving DraftPost instance");
		try {
			Session session = getSession();
			session.save(draftPost);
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
	public void updateDraft(DraftPost draftPost) {
		log.debug("updating DraftPost instance");
		try {
			Session session = getSession();
			session.update(draftPost);
			Transaction transaction = session.beginTransaction();
			transaction.commit();
			session.flush();
			session.close();
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update failed", re);
			throw re;
		}
	}

	@Override
	public DraftPost getDraftById(int draftId) {
		log.debug("getting DraftPost instance with id: " + draftId);
		try {
			Session session = getSession();
			DraftPost instance = (DraftPost) session.get("com.bbs.model.DraftPost", draftId);
			session.flush();
			session.close();
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	@Override
	public List<DraftPost> getDraftsByUserId(int userId, int pageIndex, int pageSize) {
		log.debug("finding DraftPost instances by userId: " + userId);
		try {
			String queryString = "from DraftPost as model where model.user.id = ? order by model.saveDate desc";
			Session session = getSession();
			Query queryObject = session.createQuery(queryString);
			queryObject.setParameter(0, userId);
			queryObject.setFirstResult((pageIndex - 1) * pageSize);
			queryObject.setMaxResults(pageSize);
			List<DraftPost> list = queryObject.list();
			session.flush();
			session.close();
			return list;
		} catch (RuntimeException re) {
			log.error("find by userId failed", re);
			throw re;
		}
	}

	@Override
	public DraftPost getDraftByUserIdAndKey(int userId, String draftKey) {
		log.debug("finding DraftPost instance by userId: " + userId + " and draftKey: " + draftKey);
		try {
			String queryString = "from DraftPost as model where model.user.id = ? and model.draftKey = ?";
			Session session = getSession();
			Query queryObject = session.createQuery(queryString);
			queryObject.setParameter(0, userId);
			queryObject.setParameter(1, draftKey);
			List<DraftPost> list = queryObject.list();
			session.flush();
			session.close();
			if (list != null && list.size() > 0) {
				return list.get(0);
			} else {
				return null;
			}
		} catch (RuntimeException re) {
			log.error("find by userId and draftKey failed", re);
			throw re;
		}
	}

	@Override
	public void deleteDraft(int draftId) {
		log.debug("deleting DraftPost instance with id: " + draftId);
		try {
			DraftPost draftPost = getDraftById(draftId);
			Session session = getSession();
			session.delete(draftPost);
			Transaction transaction = session.beginTransaction();
			transaction.commit();
			session.flush();
			session.close();
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	@Override
	public int getDraftCountByUserId(int userId) {
		log.debug("getting DraftPost count by userId: " + userId);
		try {
			String queryString = "select count(*) from DraftPost as model where model.user.id = ?";
			Session session = getSession();
			Query queryObject = session.createQuery(queryString);
			queryObject.setParameter(0, userId);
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