import { Injectable,signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable,tap } from 'rxjs';

import { LoginRequest, LoginResponse } from '../models/auth.model';

@Injectable({
  providedIn: 'root'
})

export class AuthService {
	
	private apiUrl = 'http://localhost:8080/api/auth';
	currentUser = signal<LoginResponse|null>(null);
	
	constructor(private http:HttpClient){}
	
	
	private loadCurrentUser(): void {
	  const storedUser = localStorage.getItem('current_user');

	  if (storedUser) {
	    try {
	      this.currentUser.set(JSON.parse(storedUser) as LoginResponse);
	    } catch {
	      this.logout();
	    }
	  }
	}
	
	login(request: LoginRequest): Observable<LoginResponse>{
		
		return this.http.post<LoginResponse>(`${this.apiUrl}/login`,request)
		.pipe(tap(response=>{
			localStorage.setItem('access_token', response.token);
			localStorage.setItem('current_user', JSON.stringify(response));

			this.currentUser.set(response);
		})
	);
	}
	
	logout(): void {

	  localStorage.removeItem('access_token');
	  localStorage.removeItem('current_user');

	  this.currentUser.set(null);
	}

	getToken(): string | null {
	  return localStorage.getItem('access_token');
	}

	getRoles(): string[] {
	  return this.currentUser()?.roles ?? [];
	}
	
	hasRole(role: string): boolean {
	  return this.getRoles().includes(`ROLE_${role}`);
	}

	isLoggedIn(): boolean {
	  return !!this.getToken();
	}
	
	whenRefresh(): void {
		
	}

}

