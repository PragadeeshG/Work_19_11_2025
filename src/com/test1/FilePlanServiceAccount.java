package com.test1;

public class FilePlanServiceAccount {
	private Integer policyDomainNameKey;
	private Integer filePlanMappingCode;
	private String filePlanMappingCodePosition;
	private String filePlanMappingCodeLength;
	private String filePlanMappingDigitsPosition;
	private String filePlanMappingDigitsLength;
	private boolean jsonValid;
	private String jsonString;
	private String baseObjectName;
	private String baseObjSerialId;
	private String jsonLength;
	private String maxIteration;
	private String longestKey;
	private String hashValue;

	public FilePlanServiceAccount() {

	}

	public FilePlanServiceAccount(Integer policyDomainNameKey, Integer filePlanMappingCode,
			String filePlanMappingCodePosition, String filePlanMappingCodeLength, String filePlanMappingDigitsPosition,
			String filePlanMappingDigitsLength, boolean jsonValid, String jsonString, String baseObjectName,
			String baseObjSerialId, String jsonLength, String maxIteration, String longestKey, String hashValue) {
		super();
		this.policyDomainNameKey = policyDomainNameKey;
		this.filePlanMappingCode = filePlanMappingCode;
		this.filePlanMappingCodePosition = filePlanMappingCodePosition;
		this.filePlanMappingCodeLength = filePlanMappingCodeLength;
		this.filePlanMappingDigitsPosition = filePlanMappingDigitsPosition;
		this.filePlanMappingDigitsLength = filePlanMappingDigitsLength;
		this.jsonValid = jsonValid;
		this.jsonString = jsonString;
		this.baseObjectName = baseObjectName;
		this.baseObjSerialId = baseObjSerialId;
		this.jsonLength = jsonLength;
		this.maxIteration = maxIteration;
		this.longestKey = longestKey;
		this.hashValue = hashValue;
	}

	public Integer getPolicyDomainNameKey() {
		return policyDomainNameKey;
	}

	public void setPolicyDomainNameKey(Integer policyDomainNameKey) {
		this.policyDomainNameKey = policyDomainNameKey;
	}

	public Integer getFilePlanMappingCode() {
		return filePlanMappingCode;
	}

	public void setFilePlanMappingCode(Integer filePlanMappingCode) {
		this.filePlanMappingCode = filePlanMappingCode;
	}

	public String getFilePlanMappingCodePosition() {
		return filePlanMappingCodePosition;
	}

	public void setFilePlanMappingCodePosition(String filePlanMappingCodePosition) {
		this.filePlanMappingCodePosition = filePlanMappingCodePosition;
	}

	public String getFilePlanMappingCodeLength() {
		return filePlanMappingCodeLength;
	}

	public void setFilePlanMappingCodeLength(String filePlanMappingCodeLength) {
		this.filePlanMappingCodeLength = filePlanMappingCodeLength;
	}

	public String getFilePlanMappingDigitsPosition() {
		return filePlanMappingDigitsPosition;
	}

	public void setFilePlanMappingDigitsPosition(String filePlanMappingDigitsPosition) {
		this.filePlanMappingDigitsPosition = filePlanMappingDigitsPosition;
	}

	public String getFilePlanMappingDigitsLength() {
		return filePlanMappingDigitsLength;
	}

	public void setFilePlanMappingDigitsLength(String filePlanMappingDigitsLength) {
		this.filePlanMappingDigitsLength = filePlanMappingDigitsLength;
	}

	public boolean isJsonValid() {
		return jsonValid;
	}

	public void setJsonValid(boolean jsonValid) {
		this.jsonValid = jsonValid;
	}

	public String getJsonString() {
		return jsonString;
	}

	public void setJsonString(String jsonString) {
		this.jsonString = jsonString;
	}

	public String getBaseObjectName() {
		return baseObjectName;
	}

	public void setBaseObjectName(String baseObjectName) {
		this.baseObjectName = baseObjectName;
	}

	public String getBaseObjSerialId() {
		return baseObjSerialId;
	}

	public void setBaseObjSerialId(String baseObjSerialId) {
		this.baseObjSerialId = baseObjSerialId;
	}

	public String getJsonLength() {
		return jsonLength;
	}

	public void setJsonLength(String jsonLength) {
		this.jsonLength = jsonLength;
	}

	public String getMaxIteration() {
		return maxIteration;
	}

	public void setMaxIteration(String maxIteration) {
		this.maxIteration = maxIteration;
	}

	public String getLongestKey() {
		return longestKey;
	}

	public void setLongestKey(String longestKey) {
		this.longestKey = longestKey;
	}

	public String getHashValue() {
		return hashValue;
	}

	public void setHashValue(String hashValue) {
		this.hashValue = hashValue;
	}

}
