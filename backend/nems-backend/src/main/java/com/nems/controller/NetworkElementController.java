package com.nems.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nems.dto.NetworkElementRequest;
import com.nems.dto.NetworkElementResponse;
import com.nems.entity.NetworkElement;
import com.nems.service.NetworkElementMapper;
import com.nems.service.NetworkElementService;

@RestController
@RequestMapping("/api/network-elements")
@CrossOrigin(origins = "http://localhost:4200")
public class NetworkElementController {

	private final NetworkElementService networkElementService;
	private final NetworkElementMapper mapper;
	
	public NetworkElementController(NetworkElementService networkElementService,
			NetworkElementMapper mapper) {
		super();
		this.networkElementService = networkElementService;
		this.mapper = mapper;
	}
	
	// Register a Network Element with default SNMP configuration
	@PreAuthorize("hasRole('ADMIN') or hasRole('OPERATOR')")
	@PostMapping
	public ResponseEntity<NetworkElementResponse> register(@RequestBody NetworkElementRequest networkElementRequest){
		
		NetworkElement networkElement = mapper.toEntity(networkElementRequest);
		NetworkElement networkElementSaved = networkElementService.registerNetworkElement(networkElement);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(networkElementSaved));
	}
	
	@GetMapping("/test")
	public String test() {
	    return "Network Element Controller is working";
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','OPERATOR','VIEWER')")
	@GetMapping
	public ResponseEntity<List<NetworkElementResponse>> getAll(){
		List<NetworkElementResponse> response = networkElementService.getAllElements().stream().map(mapper::toResponse).toList();
		return ResponseEntity.ok(response);
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','OPERATOR','VIEWER')")
	@GetMapping("/{id}")
	public ResponseEntity<NetworkElementResponse> getById(@PathVariable Long id){
		NetworkElement networkElement = networkElementService.findById(id);
	
		return ResponseEntity.ok(mapper.toResponse(networkElement));		
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','OPERATOR','VIEWER')")
	@GetMapping("/ip/{ipAddress}")
	public ResponseEntity<NetworkElementResponse> getByIpAddress(@PathVariable String ipAddress) {
		
		NetworkElement element = networkElementService.findByIpAddress(ipAddress);

        return ResponseEntity.ok(mapper.toResponse(element));
		
	}
	@PreAuthorize("hasRole('ADMIN') or hasRole('OPERATOR')")
	@PutMapping("/{id}")
	public ResponseEntity<NetworkElementResponse> update(@PathVariable Long id, @RequestBody NetworkElementRequest request){
		
		NetworkElement networkElement = mapper.toEntity(request);
		NetworkElement saved = networkElementService.updateNetworkElement(id, networkElement);
		// Reload through transactional service to initialize protocols.
        NetworkElement result =
                networkElementService.findById(saved.getId());

        return ResponseEntity.ok(mapper.toResponse(result));		
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Long id){
		networkElementService.deleteNetworkElement(id);
	
		return ResponseEntity.noContent().build();		
	}
	
}
