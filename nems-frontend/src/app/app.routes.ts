import { Routes } from '@angular/router';

import { Login } from './components/login/login';
import { NetworkElementPage } from './components/network-element-page/network-element-page';
import { authGuard } from './core/guards/auth.guard';
import { loginGuard } from './core/guards/login.guard';

export const routes: Routes = [

  {
    path: 'login',
    component: Login,
	canActivate: [loginGuard]
  },

  {
    path: 'network-elements',
    component: NetworkElementPage,
	canActivate: [authGuard]
  },

  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },

  {
    path: '**',
    redirectTo: 'login'
  }

];