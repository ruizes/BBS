package com.bbs.serviceImpl;

import java.util.List;

import com.bbs.dao.DraftPostDao;
import com.bbs.model.DraftPost;
import com.bbs.service.DraftPostBiz;

/**
 * 草稿帖子的业务逻辑实现类
 * @author 
 * @version 1.0
 */
public class DraftPostBizImpl implements DraftPostBiz {

	private DraftPostDao draftPostDao;

	@Override
	public void setDraftPostDao(DraftPostDao draftPostDao) {
		this.draftPostDao = draftPostDao;
	}

	@Override
	public void saveOrUpdateDraft(DraftPost draftPost) {
		if (draftPost.getId() == null) {
			// 新建草稿
			draftPostDao.saveDraft(draftPost);
		} else {
			// 更新草稿
			draftPostDao.updateDraft(draftPost);
		}
	}

	@Override
	public DraftPost getDraftById(int draftId) {
		return draftPostDao.getDraftById(draftId);
	}

	@Override
	public List<DraftPost> getDraftsByUserId(int userId, int pageIndex, int pageSize) {
		return draftPostDao.getDraftsByUserId(userId, pageIndex, pageSize);
	}

	@Override
	public DraftPost getDraftByUserIdAndKey(int userId, String draftKey) {
		return draftPostDao.getDraftByUserIdAndKey(userId, draftKey);
	}

	@Override
	public void deleteDraft(int draftId) {
		draftPostDao.deleteDraft(draftId);
	}

	@Override
	public int getDraftCountByUserId(int userId) {
		return draftPostDao.getDraftCountByUserId(userId);
	}

}