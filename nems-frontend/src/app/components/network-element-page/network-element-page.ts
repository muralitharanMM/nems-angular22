import { Component, inject, signal, viewChild } from '@angular/core';

import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';


import { NetworkElementList } from '../network-element-list/network-element-list';
import { NetworkElementForm } from '../network-element-form/network-element-form';
import { NetworkElement } from '../../models/network-element.model';

@Component({
  selector: 'app-network-element-page',
  standalone: true,
  imports: [NetworkElementList, NetworkElementForm],
  templateUrl: './network-element-page.html',
  styleUrl: './network-element-page.css'
})
export class NetworkElementPage {

  networkElementList = viewChild(NetworkElementList);
  networkElementForm = viewChild(NetworkElementForm);

  selectedNetworkElement = signal<NetworkElement | null>(null);
  
  private authService = inject(AuthService);
  private router = inject(Router);

  refreshNetworkElementList(): void {
    this.networkElementList()?.refresh();
  }

  onEditRequested(ne: NetworkElement): void {
    this.selectedNetworkElement.set(null);
    this.networkElementForm()?.loadForEdit(ne);
  }

  onViewRequested(ne: NetworkElement): void {
    this.selectedNetworkElement.set(ne);
  }
  
  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
  
  canManage(): boolean {
	return this.authService.hasRole('ADMIN') ||
	this.authService.hasRole('OPERATOR')
  }
  
  canDelete(): boolean {
	return this.authService.hasRole('ADMIN')
  }

}