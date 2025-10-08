package com.test1;

public class ModularDesiredBusinessAttributes {
	private long desiredBusinessAttributesCode;
	private String modularData;
	private String dataReqion;
	private String desiredBusinessAttributesTeam;
	private String contact;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public ModularDesiredBusinessAttributes() {

	}

	public ModularDesiredBusinessAttributes(long desiredBusinessAttributesCode, String modularData, String dataReqion,
			String desiredBusinessAttributesTeam, String contact, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.desiredBusinessAttributesCode = desiredBusinessAttributesCode;
		this.modularData = modularData;
		this.dataReqion = dataReqion;
		this.desiredBusinessAttributesTeam = desiredBusinessAttributesTeam;
		this.contact = contact;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getDesiredBusinessAttributesCode() {
		return desiredBusinessAttributesCode;
	}

	public void setDesiredBusinessAttributesCode(long desiredBusinessAttributesCode) {
		this.desiredBusinessAttributesCode = desiredBusinessAttributesCode;
	}

	public String getModularData() {
		return modularData;
	}

	public void setModularData(String modularData) {
		this.modularData = modularData;
	}

	public String getDataReqion() {
		return dataReqion;
	}

	public void setDataReqion(String dataReqion) {
		this.dataReqion = dataReqion;
	}

	public String getDesiredBusinessAttributesTeam() {
		return desiredBusinessAttributesTeam;
	}

	public void setDesiredBusinessAttributesTeam(String desiredBusinessAttributesTeam) {
		this.desiredBusinessAttributesTeam = desiredBusinessAttributesTeam;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
