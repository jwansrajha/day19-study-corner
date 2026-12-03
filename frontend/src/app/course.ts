import { Component, inject, signal } from '@angular/core';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { AuthService } from './auth.service';
@Component({imports:[RouterLink],template:`<a routerLink="/">← Back to subjects</a><section class="form-card notes">@if(course();as c){<small>YOUR STUDY NOTES</small><h1>{{c.title}}</h1>@for(note of c.notes;track note){<p class="note">{{note}}</p>}}@else{<p>{{error()||'Loading notes…'}}</p>}</section>`})
export class Course { private route=inject(ActivatedRoute); private auth=inject(AuthService); private router=inject(Router); course=signal<{title:string;notes:string[]}|null>(null); error=signal(''); ngOnInit(){const id=this.route.snapshot.paramMap.get('id')!;this.auth.course(id).subscribe({next:c=>this.course.set(c),error:e=>{if(e.status===401){this.auth.logout();this.router.navigate(['/login']);}else this.error.set(e.status===404?'Subject not found.':'Could not load notes.');}});} }
