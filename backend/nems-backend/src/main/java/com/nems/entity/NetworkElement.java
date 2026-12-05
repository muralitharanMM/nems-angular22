package com.nems.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.nems.entity.enums.NetworkElementStatus;
import com.nems.entity.enums.NetworkElementType;

import jakarta.persistence.*;

@Entity
@Table(name="network_elements")
public class NetworkElement {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 150)
	private String name;
	
	@Enumerated(EnumType.STRING)
    @Column(name = "ne_type", nullable = false)
	private NetworkElementType type;
	
	@Column(name = "ip_address", nullable = false,unique = true, length = 45)
	private String ipAddress;
	
	@Column(length = 100)
	private String vendor;
	 
	@Column(length = 100)
	private String model;
	
	@Column(length = 100)
	private String location;
	
	@Column(length = 100)
	private String description;
	
	@Enumerated(EnumType.STRING)
    @Column(nullable = false)	
	private NetworkElementStatus status = NetworkElementStatus.ACTIVE;
	
	 @OneToMany(
		        mappedBy = "networkElement",
		        cascade = CascadeType.ALL,
		        orphanRemoval = true
		    )
	private List<ProtocolConfiguration> protocols = new ArrayList<>();
	 
	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;
	
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
	
	 @PrePersist
	    protected void onCreate() {
	        createdAt = LocalDateTime.now();
	        updatedAt = LocalDateTime.now();
	    }
	 
	@PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
	
	// Maintain both sides of the entity relationship
    public void addProtocol(ProtocolConfiguration protocol) {
        protocols.add(protocol);
        protocol.setNetworkElement(this);
    }

    public void removeProtocol(ProtocolConfiguration protocol) {
        protocols.remove(protocol);
        protocol.setNetworkElement(null);
    }
	
	public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public NetworkElementType getType() {
        return type;
    }

    public void setType(NetworkElementType type) {
        this.type = type;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public NetworkElementStatus getStatus() {
        return status;
    }

    public void setStatus(NetworkElementStatus status) {
        this.status = status;
    }

    public List<ProtocolConfiguration> getProtocols() {
        return protocols;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
	
}
