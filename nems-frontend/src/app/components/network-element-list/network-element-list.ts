import { Component, OnInit, input,inject, signal, output } from '@angular/core';
import { NetworkElementService } from '../../services/network-element.service';
import { NetworkElement } from '../../models/network-element.model';

@Component({
  selector: 'app-network-element-list',
  standalone: true,
  templateUrl: './network-element-list.html',
  styleUrl: './network-element-list.css'
})
export class NetworkElementList implements OnInit {

  private service = inject(NetworkElementService);

  canManage = input<boolean>(false);
  canDelete = input<boolean>(false);
  
  networkElements = signal<NetworkElement[]>([]);
  loading = signal(true);
  errorMessage = signal('');
  deleteMessage = signal('');
  
  editRequested = output<NetworkElement>();
  viewRequested = output<NetworkElement>();

  ngOnInit(): void {
    this.loadNetworkElements();
  }

  
  
  loadNetworkElements(): void {
    this.loading.set(true);

    this.service.getAll().subscribe({
      next: (data) => {
        this.networkElements.set(data);
        this.loading.set(false);
      },
      error: (error) => {
        console.error('Error loading Network Elements', error);
        this.errorMessage.set('Unable to load Network Elements');
        this.loading.set(false);
      }
    });
  }
  
  deleteNetworkElement(ne: NetworkElement): void {

    const confirmed = window.confirm(
      `Are you sure you want to delete ${ne.name}?`
    );

    if (!confirmed) {
      return;
    }

    this.service.delete(ne.id).subscribe({
      next: () => {
        this.deleteMessage.set(
          `Network Element ${ne.name} deleted successfully`
        );

        this.loadNetworkElements();
      },
      error: (error) => {
        console.error('Delete failed', error);
        this.errorMessage.set('Unable to delete Network Element');
      }
    });
  }
  
  refresh(): void{
	this.loadNetworkElements();
  }
}