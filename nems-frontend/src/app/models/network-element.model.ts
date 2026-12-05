export interface ProtocolConfiguration {
	
	id: number;
	protocolType: string;
	snmpVersion: string | null;
	port: number;
	timeoutMs: number;
	retryCount: number;
	enabled: boolean;
	
}

export interface NetworkElement {
	
	id: number;
	name: string;
	type: string;
	ipAddress: string;
	vendor: string;
	model: string;
	location: string;
	description: string;
	status: string;
	createdAt: string;
	updatedAt: string;
	protocols: ProtocolConfiguration[];
}