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
	private Timestamp saveDate;
	private Integer versionType; // 0: 草稿, 1: 正式版本
	private String versionDesc; // 版本描述

	// Constructors

	/** default constructor */
	public PostVersion() {
	}

	/** minimal constructor */
	public PostVersion(Post post, User user, String title, String cardContent,
			Timestamp saveDate, Integer versionType) {
		this.post = post;
		this.user = user;
		this.title = title;
		this.cardContent = cardContent;
		this.saveDate = saveDate;
		this.versionType = versionType;
	}

	/** full constructor */
	public PostVersion(Post post, User user, String title, String cardContent,
			Timestamp saveDate, Integer versionType, String versionDesc) {
		this.post = post;
		this.user = user;
		this.title = title;
		this.cardContent = cardContent;
		this.saveDate = saveDate;
		this.versionType = versionType;
		this.versionDesc = versionDesc;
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

	public Timestamp getSaveDate() {
		return this.saveDate;
	}

	public void setSaveDate(Timestamp saveDate) {
		this.saveDate = saveDate;
	}

	public Integer getVersionType() {
		return this.versionType;
	}

	public void setVersionType(Integer versionType) {
		this.versionType = versionType;
	}

	public String getVersionDesc() {
		return this.versionDesc;
	}

	public void setVersionDesc(String versionDesc) {
		this.versionDesc = versionDesc;
	}

}