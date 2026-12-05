import { Component, inject, signal, viewChild } from '@angular/core';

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

}