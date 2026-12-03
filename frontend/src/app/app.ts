import { Component, inject } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { AuthService } from './auth.service';
@Component({selector:'app-root',imports:[RouterLink,RouterOutlet],template:`<header><a class="brand" routerLink="/">Study Corner ♡</a><nav><a routerLink="/">Home</a>@if(auth.token()){<button class="outline" (click)="logout()">Log out</button>}@else{<a routerLink="/login">Login</a><a class="button" routerLink="/register">Join us</a>}</nav></header><main><router-outlet/></main><footer>Study Corner · A little progress every day.</footer>`})
export class App { auth=inject(AuthService); router=inject(Router); logout(){this.auth.logout();this.router.navigate(['/login']);} }
