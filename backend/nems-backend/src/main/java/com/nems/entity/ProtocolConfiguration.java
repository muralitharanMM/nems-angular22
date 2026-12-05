package com.nems.entity;

import java.time.LocalDateTime;

import com.nems.entity.enums.ProtocolType;
import com.nems.entity.enums.SnmpVersion;

import jakarta.persistence.*;

@Entity
@Table(name = "protocol_configurations")
public class ProtocolConfiguration {

	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "network_element_id", nullable = false)
	private NetworkElement networkElement;
	
	@Enumerated(EnumType.STRING)
    @Column(name = "protocol_type", nullable = false)
	private ProtocolType protocolType = ProtocolType.SNMP;
	
	@Enumerated(EnumType.STRING)
    @Column(name = "snmp_version")
	private SnmpVersion snmpVersion = SnmpVersion.V2C;
	
	@Column(nullable = false)
	private Integer port = 161;
	
	@Column(name = "timeout_ms", nullable = false)
	private Integer timeoutMs = 5000;
	
	@Column(name = "retry_count", nullable = false)
	private Integer retryCount = 3;
	
	@Column(nullable = false)
	private boolean enabled = true;
	
	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;
	 @PrePersist
	    protected void onCreate() {
	        createdAt = LocalDateTime.now();
	    }
	
	 public Long getId() {
	        return id;
	    }

	    public NetworkElement getNetworkElement() {
	        return networkElement;
	    }

	    public void setNetworkElement(NetworkElement networkElement) {
	        this.networkElement = networkElement;
	    }

	    public ProtocolType getProtocolType() {
	        return protocolType;
	    }

	    public void setProtocolType(ProtocolType protocolType) {
	        this.protocolType = protocolType;
	    }

	    public SnmpVersion getSnmpVersion() {
	        return snmpVersion;
	    }

	    public void setSnmpVersion(SnmpVersion snmpVersion) {
	        this.snmpVersion = snmpVersion;
	    }

	    public Integer getPort() {
	        return port;
	    }

	    public void setPort(Integer port) {
	        this.port = port;
	    }

	    public Integer getTimeoutMs() {
	        return timeoutMs;
	    }

	    public void setTimeoutMs(Integer timeoutMs) {
	        this.timeoutMs = timeoutMs;
	    }

	    public Integer getRetryCount() {
	        return retryCount;
	    }

	    public void setRetryCount(Integer retryCount) {
	        this.retryCount = retryCount;
	    }

	    public boolean isEnabled() {
	        return enabled;
	    }

	    public void setEnabled(boolean enabled) {
	        this.enabled = enabled;
	    }

	    public LocalDateTime getCreatedAt() {
	        return createdAt;
	    }
	
	
}
