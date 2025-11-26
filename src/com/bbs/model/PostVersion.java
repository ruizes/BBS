package com.bbs.model;

import java.sql.Timestamp;

/**
 * PostVersion entity. @author MyEclipse Persistence Tools
 */

public class PostVersion implements java.io.Serializable {

	// Fields

	private Integer id;
	private Post post;
	private User user;
	private String title;
	private String cardContent;
	private Timestamp versionDate;
	private Integer versionNumber;

	// Constructors

	/** default constructor */
	public PostVersion() {
	}

	/** minimal constructor */
	public PostVersion(Post post, User user, String title, String cardContent, Timestamp versionDate, Integer versionNumber) {
		this.post = post;
		this.user = user;
		this.title = title;
		this.cardContent = cardContent;
		this.versionDate = versionDate;
		this.versionNumber = versionNumber;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Post getPost() {
		return this.post;
	}

	public void setPost(Post post) {
		this.post = post;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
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

	public Timestamp getVersionDate() {
		return this.versionDate;
	}

	public void setVersionDate(Timestamp versionDate) {
		this.versionDate = versionDate;
	}

	public Integer getVersionNumber() {
		return this.versionNumber;
	}

	public void setVersionNumber(Integer versionNumber) {
		this.versionNumber = versionNumber;
	}

	public String getTime() {
		String time = getVersionDate().toString();
		int index = time.indexOf('.');
		if (index != -1)
			return time.substring(0, index);
		else return time;
	}

}