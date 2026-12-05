package com.nems.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.nems.entity.enums.NetworkElementStatus;
import com.nems.entity.enums.NetworkElementType;

public class NetworkElementResponse {

	
	private Long id;
    private String name;
    private NetworkElementType type;
    private String ipAddress;
    private String vendor;
    private String model;
    private String location;
    private String description;
    private NetworkElementStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<ProtocolConfigurationResponse> protocols;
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
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the type
	 */
	public NetworkElementType getType() {
		return type;
	}
	/**
	 * @param type the type to set
	 */
	public void setType(NetworkElementType type) {
		this.type = type;
	}
	/**
	 * @return the ipAddress
	 */
	public String getIpAddress() {
		return ipAddress;
	}
	/**
	 * @param ipAddress the ipAddress to set
	 */
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	/**
	 * @return the vendor
	 */
	public String getVendor() {
		return vendor;
	}
	/**
	 * @param vendor the vendor to set
	 */
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	/**
	 * @return the model
	 */
	public String getModel() {
		return model;
	}
	/**
	 * @param model the model to set
	 */
	public void setModel(String model) {
		this.model = model;
	}
	/**
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}
	/**
	 * @param location the location to set
	 */
	public void setLocation(String location) {
		this.location = location;
	}
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}
	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}
	/**
	 * @return the status
	 */
	public NetworkElementStatus getStatus() {
		return status;
	}
	/**
	 * @param status the status to set
	 */
	public void setStatus(NetworkElementStatus status) {
		this.status = status;
	}
	/**
	 * @return the createdAt
	 */
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	/**
	 * @param createdAt the createdAt to set
	 */
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	/**
	 * @return the updatedAt
	 */
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	/**
	 * @param updatedAt the updatedAt to set
	 */
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	/**
	 * @return the protocols
	 */
	public List<ProtocolConfigurationResponse> getProtocols() {
		return protocols;
	}
	/**
	 * @param protocols the protocols to set
	 */
	public void setProtocols(List<ProtocolConfigurationResponse> protocols) {
		this.protocols = protocols;
	}
    
    
	    
}
