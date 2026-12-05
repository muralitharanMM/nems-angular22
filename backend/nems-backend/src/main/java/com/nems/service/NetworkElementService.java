package com.nems.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.nems.entity.NetworkElement;
import com.nems.entity.ProtocolConfiguration;
import com.nems.entity.enums.ProtocolType;
import com.nems.entity.enums.SnmpVersion;
import com.nems.repository.NetworkElementRepository;

import jakarta.transaction.Transactional;

@Service
public class NetworkElementService {

	private static final Logger logger = LoggerFactory.getLogger(NetworkElementService.class);
	private final NetworkElementRepository networkElementRepository;
	
	public  NetworkElementService(NetworkElementRepository networkElementRepository) {
		this.networkElementRepository = networkElementRepository;
	}
	
	/**
     * Registers a Network Element and creates its default SNMP configuration.
     *
     * Both database operations are part of one transaction.
     */
	@Transactional
	public NetworkElement registerNetworkElement(NetworkElement networkElement) {
		logger.info("Registering Network Element: {}",networkElement.getName());
		
		// Validate the IP address before attempting database insertion.
		if(networkElement.getIpAddress()==null || networkElement.getIpAddress().isBlank()) {
			throw new IllegalArgumentException("Valid IP address is required ");
		}
		// Prevent duplicate IP addresses
		if(networkElementRepository.existsByIpAddress(networkElement.getIpAddress())) {
			throw new IllegalArgumentException("IP Address is alredy registered ");
		}
			
		if (networkElement.getProtocols() == null || networkElement.getProtocols().isEmpty()) {
			ProtocolConfiguration snmpConfiguration = new ProtocolConfiguration();
			snmpConfiguration.setProtocolType(ProtocolType.SNMP);
			snmpConfiguration.setSnmpVersion(SnmpVersion.V2C);
			snmpConfiguration.setPort(161);
			snmpConfiguration.setTimeoutMs(5000);
			snmpConfiguration.setRetryCount(3);
			snmpConfiguration.setEnabled(true);
			// Maintain both sides of the entity relationship.
			networkElement.addProtocol(snmpConfiguration);
		}
     // CascadeType.ALL saves the NE and its child configuration.
        NetworkElement savedElement = networkElementRepository.save(networkElement);
        logger.info("Network Element registered successfully. ID: {}",savedElement.getId());

        return savedElement;
	}
    
    @Transactional
    public NetworkElement findByIpAddress(String ipAddress) {

        NetworkElement networkElement =
                networkElementRepository.findByIpAddress(ipAddress)
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Network Element not found with IP: " + ipAddress));

        // Initialize protocols while Hibernate session is active.
        networkElement.getProtocols().size();

        return networkElement;
    }
    /**
     * Retrieves all registered Network Elements.
     */
    @Transactional
    public List<NetworkElement> getAllNetworkElements() {
        return networkElementRepository.findAll();
    }
    
    @Transactional
    public NetworkElement findById(Long id) {
    	NetworkElement networkElement = networkElementRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Network Element not found with ID "+id));
    	networkElement.getProtocols().size();
    	return networkElement;
    }
	
    @Transactional
    public List<NetworkElement> getAllElements(){
    	List<NetworkElement> elements = networkElementRepository.findAll();
    	elements.forEach(element->element.getProtocols().size());
    	return elements;
    }
    
    
    @Transactional
    public NetworkElement updateNetworkElement(Long id, NetworkElement updatedElement) {
    	NetworkElement existing = networkElementRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("NE not found with "+id));
    	if(!existing.getIpAddress().equals(updatedElement.getIpAddress()) && 
    			networkElementRepository.existsByIpAddress(updatedElement.getIpAddress())) {
    		throw new IllegalArgumentException("IP address already registered: " + updatedElement.getIpAddress());
    	}
    	existing.setName(updatedElement.getName());
        existing.setType(updatedElement.getType());
        existing.setIpAddress(updatedElement.getIpAddress());
        existing.setVendor(updatedElement.getVendor());
        existing.setModel(updatedElement.getModel());
        existing.setLocation(updatedElement.getLocation());
        existing.setDescription(updatedElement.getDescription());
        existing.setStatus(updatedElement.getStatus());
        logger.info("going to check protocol ...");
        if(!updatedElement.getProtocols().isEmpty()) {
        	logger.info("updated NE is not empty so having new protocol already !");
        	ProtocolConfiguration newProtocol = updatedElement.getProtocols().get(0);     
        	
        	ProtocolConfiguration existingProtocol = existing.getProtocols().stream().findFirst().orElse(null);
        	 
        	if (existingProtocol != null) {
        		logger.info("NE already having protocol");
                 existingProtocol.setProtocolType(newProtocol.getProtocolType());
                 existingProtocol.setSnmpVersion(newProtocol.getSnmpVersion());
                 existingProtocol.setPort(newProtocol.getPort());
                 existingProtocol.setTimeoutMs(newProtocol.getTimeoutMs());
                 existingProtocol.setRetryCount(newProtocol.getRetryCount());
                 existingProtocol.setEnabled(newProtocol.isEnabled());
             } else { 
            	 logger.info("NE is not having protocol details !");
                 existing.addProtocol(newProtocol);
             }
        }
        logger.info("Updated Network Element ID: {}", id);
        
        return networkElementRepository.save(existing);
    }
    
    @Transactional
    public void deleteNetworkElement(Long id) {
    	
    	NetworkElement existing = networkElementRepository.findById(id).orElseThrow((()->new IllegalArgumentException("Already deleted !")));
    	networkElementRepository.delete(existing);
    	logger.info("Deleted Network Element ID: {}", id);
    	
    }
}
