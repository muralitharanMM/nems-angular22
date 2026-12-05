import { Component,inject, signal,output } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NetworkElement } from '../../models/network-element.model';
import { NetworkElementService } from '../../services/network-element.service';


interface NetworkElementFormData {
  name: string;
  type: string;
  ipAddress: string;
  vendor: string;
  model: string;
  description: string;
  location: string;
  status: string;
  protocolType: string;
  snmpVersion: string | null;
  port: number;
  timeoutMs: number;
  retryCount: number;
  protocolEnabled: boolean;
}

@Component({ 
  selector: 'app-network-element-form',
  styleUrl: './network-element-form.css',
  templateUrl: './network-element-form.html',
  standalone: true,
  imports: [FormsModule]
  
})

export class NetworkElementForm {
		
	private service = inject(NetworkElementService);
	message = signal('');
	errorMessage = signal('');
	elementCreated = output<void>();
	editId = signal<number | null>(null);	
	
	networkElement: NetworkElementFormData={
		name:'',
		type:'ROUTER',
		ipAddress:'',
		vendor:'',
		model:'',
		description:'',
		location:'',
		status:'ACTIVE',
		protocolType:'SNMP',
		snmpVersion: 'V2C',
		port: 161,
		timeoutMs:5000,
		retryCount: 3,
		protocolEnabled: true
	}
	
	onProtocolChange(): void {
		
		if(this.networkElement.protocolType==='SNMP'){
			this.networkElement.port=161;
			this.networkElement.snmpVersion='V2C';
		}  else if (this.networkElement.protocolType === 'NETCONF') {
		  this.networkElement.port = 830;
		  this.networkElement.snmpVersion = null;
		} else if (this.networkElement.protocolType === 'SSH') {
		  this.networkElement.port = 22;
		  this.networkElement.snmpVersion = null;
		} else if (this.networkElement.protocolType === 'RESTCONF') {
		  this.networkElement.port = 443;
		  this.networkElement.snmpVersion = null;
		}
	}
	
	onSubmit(): void {

	  this.message.set('');
	  this.errorMessage.set('');

	  const id = this.editId();

	  const request = id !== null
	    ? this.service.update(id, this.networkElement)
	    : this.service.create(this.networkElement);

	  request.subscribe({
	    next: () => {

	      this.message.set(
	        id !== null
	          ? 'Network Element updated successfully'
	          : 'Network Element registered successfully'
	      );

	      this.editId.set(null);
	      this.elementCreated.emit();

	      this.resetForm();
	    },
	    error: (error) => {
	      console.error('Network Element save failed', error);
	      this.errorMessage.set('Unable to save Network Element');
	    }
	  });
	}
	
	resetForm(): void {
	  this.networkElement = {
	    name: '',
	    type: 'ROUTER',
	    ipAddress: '',
	    vendor: '',
	    model: '',
	    location: '',
	    description: '',
	    status: 'ACTIVE',
	    protocolType: 'SNMP',
	    snmpVersion: 'V2C',
	    port: 161,
	    timeoutMs: 5000,
	    retryCount: 3,
	    protocolEnabled: true
	  };
	}
	
	cancelEdit(): void {
	  this.editId.set(null);
	  this.resetForm();
	  this.message.set('');
	  this.errorMessage.set('');
	}
	
	loadForEdit(ne: NetworkElement): void {

	  this.editId.set(ne.id);

	  const protocol = ne.protocols?.[0];

	  this.networkElement = {
	    name: ne.name,
	    type: ne.type,
	    ipAddress: ne.ipAddress,
	    vendor: ne.vendor ?? '',
	    model: ne.model ?? '',
	    location: ne.location ?? '',
	    description: ne.description ?? '',
	    status: ne.status,
	    protocolType: protocol?.protocolType ?? 'SNMP',
	    snmpVersion: protocol?.snmpVersion ?? 'V2C',
	    port: protocol?.port ?? 161,
	    timeoutMs: protocol?.timeoutMs ?? 5000,
	    retryCount: protocol?.retryCount ?? 3,
	    protocolEnabled: protocol?.enabled ?? true
	  };

	  this.message.set('');
	  this.errorMessage.set('');

	  window.scrollTo({ top: 0, behavior: 'smooth' });
	}
	
}
