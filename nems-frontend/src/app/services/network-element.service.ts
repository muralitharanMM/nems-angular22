import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { NetworkElement } from '../models/network-element.model';

@Injectable({
  providedIn: 'root'
})

export class NetworkElementService {

  private http = inject(HttpClient);

  private apiUrl = 'http://localhost:8080/api/network-elements';

  getAll(): Observable<NetworkElement[]> {
    return this.http.get<NetworkElement[]>(this.apiUrl);
  }

  getById(id: number): Observable<NetworkElement> {
    return this.http.get<NetworkElement>(`${this.apiUrl}/${id}`);
  }
  
  create(networkElement: any): Observable<NetworkElement> {
	return this.http.post<NetworkElement>(this.apiUrl,networkElement);
  }
  
  update(id: number,networkElement: any): Observable<NetworkElement>{
	return this.http.put<NetworkElement>(
		`${this.apiUrl}/${id}`,networkElement
	);
  }
  
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
  
}