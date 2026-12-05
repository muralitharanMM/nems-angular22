package com.nems.dto;

import com.nems.entity.enums.NetworkElementStatus;
import com.nems.entity.enums.NetworkElementType;
import com.nems.entity.enums.ProtocolType;
import com.nems.entity.enums.SnmpVersion;

public class NetworkElementRequest {

	private String name;
    private NetworkElementType type;
    private String ipAddress;
    private String vendor;
    private String model;
    private String location;
    private String description;
    private NetworkElementStatus status;
    private Boolean enabled;
    private ProtocolType protocolType;
    private SnmpVersion snmpVersion;
    private Integer port;
    private Integer timeoutMs;
    private Integer retryCount;
    private Boolean protocolEnabled;
    
        
    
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
	 * @return the protocolEnabled
	 */
	public Boolean getProtocolEnabled() {
		return protocolEnabled;
	}
	/**
	 * @param protocolEnabled the protocolEnabled to set
	 */
	public void setProtocolEnabled(Boolean protocolEnabled) {
		this.protocolEnabled = protocolEnabled;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @return the type
	 */
	public NetworkElementType getType() {
		return type;
	}
	/**
	 * @return the ipAddress
	 */
	public String getIpAddress() {
		return ipAddress;
	}
	/**
	 * @return the vendor
	 */
	public String getVendor() {
		return vendor;
	}
	/**
	 * @return the model
	 */
	public String getModel() {
		return model;
	}
	/**
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}
	/**
	 * @return the status
	 */
	public NetworkElementStatus getStatus() {
		return status;
	}
	
	/**
	 * @param type the type to set
	 */
	public void setType(NetworkElementType type) {
		this.type = type;
	}
	/**
	 * @param vendor the vendor to set
	 */
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	/**
	 * @param status the status to set
	 */
	public void setStatus(NetworkElementStatus status) {
		this.status = status;
	}
    
    
    
}
