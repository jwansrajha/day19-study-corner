import { Injectable, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
@Injectable({providedIn:'root'})
export class AuthService {
  private http = inject(HttpClient);
  token = signal(localStorage.getItem('study-token'));
  register(data: {name:string; email:string; password:string; confirm:string}) { return this.http.post('/api/register',data); }
  login(data: {email:string; password:string}) { return this.http.post<{token:string}>('/api/login',data); }
  saveToken(token:string) { localStorage.setItem('study-token',token); this.token.set(token); }
  logout() { localStorage.removeItem('study-token'); this.token.set(null); }
  course(id:string) { return this.http.get<{title:string; notes:string[]}>('/api/course/'+encodeURIComponent(id),{headers:{Authorization:'Bearer '+this.token()}}); }
}
