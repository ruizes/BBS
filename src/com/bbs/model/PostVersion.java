package com.bbs.model;

import java.sql.Timestamp;

/**
 * PostVersion entity. @author MyEclipse Persistence Tools
 */

public class PostVersion implements java.io.Serializable {

	// Fields

	private Integer id;
	private Post post;
	private String title;
	private String cardContent;
	private Timestamp saveDate;
	private Integer versionNum;

	// Constructors

	/** default constructor */
	public PostVersion() {
	}

	/** minimal constructor */
	public PostVersion(Post post, String title, String cardContent, Timestamp saveDate) {
		this.post = post;
		this.title = title;
		this.cardContent = cardContent;
		this.saveDate = saveDate;
	}

	/** full constructor */
	public PostVersion(Post post, String title, String cardContent, Timestamp saveDate, Integer versionNum) {
		this.post = post;
		this.title = title;
		this.cardContent = cardContent;
		this.saveDate = saveDate;
		this.versionNum = versionNum;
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

	public Integer getVersionNum() {
		return this.versionNum;
	}

	public void setVersionNum(Integer versionNum) {
		this.versionNum = versionNum;
	}

	public String getTime() {
		String time = getSaveDate().toString();
		int index = time.indexOf('.');
		if (index != -1)
			return time.substring(0, index);
		else return time;
	}

}