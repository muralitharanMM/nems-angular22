package com.nems.dto;

import com.nems.entity.enums.ProtocolType;
import com.nems.entity.enums.SnmpVersion;

public class ProtocolConfigurationResponse {

	private Long id;
    private ProtocolType protocolType;
    private SnmpVersion snmpVersion;
    private Integer port;
    private Integer timeoutMs;
    private Integer retryCount;
    private Boolean enabled;
	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * @return the protocolType
	 */
	public ProtocolType getProtocolType() {
		return protocolType;
	}
	/**
	 * @param protocolType the protocolType to set
	 */
	public void setProtocolType(ProtocolType protocolType) {
		this.protocolType = protocolType;
	}
	/**
	 * @return the snmpVersion
	 */
	public SnmpVersion getSnmpVersion() {
		return snmpVersion;
	}
	/**
	 * @param snmpVersion the snmpVersion to set
	 */
	public void setSnmpVersion(SnmpVersion snmpVersion) {
		this.snmpVersion = snmpVersion;
	}
	/**
	 * @return the port
	 */
	public Integer getPort() {
		return port;
	}
	/**
	 * @param port the port to set
	 */
	public void setPort(Integer port) {
		this.port = port;
	}
	/**
	 * @return the timeoutMs
	 */
	public Integer getTimeoutMs() {
		return timeoutMs;
	}
	/**
	 * @param timeoutMs the timeoutMs to set
	 */
	public void setTimeoutMs(Integer timeoutMs) {
		this.timeoutMs = timeoutMs;
	}
	/**
	 * @return the retryCount
	 */
	public Integer getRetryCount() {
		return retryCount;
	}
	/**
	 * @param retryCount the retryCount to set
	 */
	public void setRetryCount(Integer retryCount) {
		this.retryCount = retryCount;
	}
	/**
	 * @return the enabled
	 */
	public Boolean getEnabled() {
		return enabled;
	}
	/**
	 * @param enabled the enabled to set
	 */
	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}
    
    
	    
}
