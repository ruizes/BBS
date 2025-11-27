package com.bbs.model;

import java.sql.Timestamp;

/**
 * DraftPost entity. @author MyEclipse Persistence Tools
 */

public class DraftPost implements java.io.Serializable {

	// Fields

	private Integer id;
	private User user;
	private SubForum subForum;
	private String title;
	private String cardContent;
	private Timestamp saveDate;
	private String draftKey;

	// Constructors

	/** default constructor */
	public DraftPost() {
	}

	/** minimal constructor */
	public DraftPost(User user, String title, String cardContent, Timestamp saveDate, String draftKey) {
		this.user = user;
		this.title = title;
		this.cardContent = cardContent;
		this.saveDate = saveDate;
		this.draftKey = draftKey;
	}

	/** full constructor */
	public DraftPost(User user, SubForum subForum, String title, String cardContent, Timestamp saveDate, String draftKey) {
		this.user = user;
		this.subForum = subForum;
		this.title = title;
		this.cardContent = cardContent;
		this.saveDate = saveDate;
		this.draftKey = draftKey;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public SubForum getSubForum() {
		return this.subForum;
	}

	public void setSubForum(SubForum subForum) {
		this.subForum = subForum;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCardContent() {
		return this.cardContent;
	}

	public void setCardContent(String cardContent) {
		this.cardContent = cardContent;
	}

	public Timestamp getSaveDate() {
		return this.saveDate;
	}

	public void setSaveDate(Timestamp saveDate) {
		this.saveDate = saveDate;
	}

	public String getDraftKey() {
		return this.draftKey;
	}

	public void setDraftKey(String draftKey) {
		this.draftKey = draftKey;
	}

	public String getTime() {
		String time = getSaveDate().toString();
		int index = time.indexOf('.');
		if (index != -1)
			return time.substring(0, index);
		else return time;
	}

}