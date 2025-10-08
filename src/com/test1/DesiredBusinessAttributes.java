package com.test1;

public class DesiredBusinessAttributes {
	private long desiredBusinessAttributesCode;
	private String desiredBusinessAttributesName;
	private String desiredBusinessAttributesDesc;
	private String remarks;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public DesiredBusinessAttributes() {

	}

	public DesiredBusinessAttributes(long desiredBusinessAttributesCode, String desiredBusinessAttributesName,
			String desiredBusinessAttributesDesc, String remarks, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.desiredBusinessAttributesCode = desiredBusinessAttributesCode;
		this.desiredBusinessAttributesName = desiredBusinessAttributesName;
		this.desiredBusinessAttributesDesc = desiredBusinessAttributesDesc;
		this.remarks = remarks;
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

	public String getDesiredBusinessAttributesName() {
		return desiredBusinessAttributesName;
	}

	public void setDesiredBusinessAttributesName(String desiredBusinessAttributesName) {
		this.desiredBusinessAttributesName = desiredBusinessAttributesName;
	}

	public String getDesiredBusinessAttributesDesc() {
		return desiredBusinessAttributesDesc;
	}

	public void setDesiredBusinessAttributesDesc(String desiredBusinessAttributesDesc) {
		this.desiredBusinessAttributesDesc = desiredBusinessAttributesDesc;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
