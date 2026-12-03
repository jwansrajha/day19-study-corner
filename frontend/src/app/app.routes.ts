import { Routes } from '@angular/router';
import { Home } from './home';
import { AuthForm } from './auth-form';
import { Course } from './course';
import { authGuard } from './auth.guard';
export const routes: Routes=[{path:'',component:Home},{path:'login',component:AuthForm,data:{register:false}},{path:'register',component:AuthForm,data:{register:true}},{path:'course/:id',component:Course,canActivate:[authGuard]},{path:'**',redirectTo:''}];
