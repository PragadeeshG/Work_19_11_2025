package com.test1;

public class FilePlanServiceAccountResponse {
	private Integer filePlanMappingId;
	private String filePlanMappingOwner;
	private boolean activeAccount;
	private Integer filePlanMappingTypeId;
	private String filePlanMappingType;
	private String filePlanMappingStatus;
	private Integer filePlanMappingDescription;
	private Integer authorizerCount;
	private String accountCountryCode;
	private Integer accountRegionCode;
	private String accountDefinition;
	private String status;
	private String remarks;

	public FilePlanServiceAccountResponse() {

	}

	public FilePlanServiceAccountResponse(Integer filePlanMappingId, String filePlanMappingOwner, boolean activeAccount,
			Integer filePlanMappingTypeId, String filePlanMappingType, String filePlanMappingStatus,
			Integer filePlanMappingDescription, Integer authorizerCount, String accountCountryCode,
			Integer accountRegionCode, String accountDefinition, String status, String remarks) {
		super();
		this.filePlanMappingId = filePlanMappingId;
		this.filePlanMappingOwner = filePlanMappingOwner;
		this.activeAccount = activeAccount;
		this.filePlanMappingTypeId = filePlanMappingTypeId;
		this.filePlanMappingType = filePlanMappingType;
		this.filePlanMappingStatus = filePlanMappingStatus;
		this.filePlanMappingDescription = filePlanMappingDescription;
		this.authorizerCount = authorizerCount;
		this.accountCountryCode = accountCountryCode;
		this.accountRegionCode = accountRegionCode;
		this.accountDefinition = accountDefinition;
		this.status = status;
		this.remarks = remarks;
	}

	public Integer getFilePlanMappingId() {
		return filePlanMappingId;
	}

	public void setFilePlanMappingId(Integer filePlanMappingId) {
		this.filePlanMappingId = filePlanMappingId;
	}

	public String getFilePlanMappingOwner() {
		return filePlanMappingOwner;
	}

	public void setFilePlanMappingOwner(String filePlanMappingOwner) {
		this.filePlanMappingOwner = filePlanMappingOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getFilePlanMappingTypeId() {
		return filePlanMappingTypeId;
	}

	public void setFilePlanMappingTypeId(Integer filePlanMappingTypeId) {
		this.filePlanMappingTypeId = filePlanMappingTypeId;
	}

	public String getFilePlanMappingType() {
		return filePlanMappingType;
	}

	public void setFilePlanMappingType(String filePlanMappingType) {
		this.filePlanMappingType = filePlanMappingType;
	}

	public String getFilePlanMappingStatus() {
		return filePlanMappingStatus;
	}

	public void setFilePlanMappingStatus(String filePlanMappingStatus) {
		this.filePlanMappingStatus = filePlanMappingStatus;
	}

	public Integer getFilePlanMappingDescription() {
		return filePlanMappingDescription;
	}

	public void setFilePlanMappingDescription(Integer filePlanMappingDescription) {
		this.filePlanMappingDescription = filePlanMappingDescription;
	}

	public Integer getAuthorizerCount() {
		return authorizerCount;
	}

	public void setAuthorizerCount(Integer authorizerCount) {
		this.authorizerCount = authorizerCount;
	}

	public String getAccountCountryCode() {
		return accountCountryCode;
	}

	public void setAccountCountryCode(String accountCountryCode) {
		this.accountCountryCode = accountCountryCode;
	}

	public Integer getAccountRegionCode() {
		return accountRegionCode;
	}

	public void setAccountRegionCode(Integer accountRegionCode) {
		this.accountRegionCode = accountRegionCode;
	}

	public String getAccountDefinition() {
		return accountDefinition;
	}

	public void setAccountDefinition(String accountDefinition) {
		this.accountDefinition = accountDefinition;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
