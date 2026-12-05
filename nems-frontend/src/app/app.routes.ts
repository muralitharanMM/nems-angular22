import { Routes } from '@angular/router';

import { Login } from './components/login/login';
import { NetworkElementPage } from './components/network-element-page/network-element-page';

export const routes: Routes = [

  {
    path: 'login',
    component: Login
  },

  {
    path: 'network-elements',
    component: NetworkElementPage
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