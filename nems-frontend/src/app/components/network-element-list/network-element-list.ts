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
  selectedForDelete = signal<NetworkElement | null>(null);
  deleting = signal(false);
  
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
  
  // Opens the confirmation modal
  confirmDelete(ne: NetworkElement): void {
    this.selectedForDelete.set(ne);
  }
 
  // Closes the modal
  cancelDelete(): void {
    if (!this.deleting()) {
      this.selectedForDelete.set(null);
    }
  }
  
  // Executes deletion only after confirmation
  deleteNetworkElement(): void {
    const ne = this.selectedForDelete();

    if (!ne || this.deleting()) {
      return;
    }

    this.deleting.set(true);
    this.errorMessage.set('');
    this.deleteMessage.set('');

    this.service.delete(ne.id).subscribe({
      next: () => {
        this.deleteMessage.set(
          `Network Element ${ne.name} deleted successfully`
        );

        this.selectedForDelete.set(null);
        this.deleting.set(false);
        this.loadNetworkElements();
      },
      error: (error) => {
        console.error('Delete failed', error);

        this.errorMessage.set(
          'Unable to delete Network Element'
        );

        this.deleting.set(false);
      }
    });
  }
  
  refresh(): void{
	this.loadNetworkElements();
  }
}