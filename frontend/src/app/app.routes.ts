import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: '/usuarios', pathMatch: 'full' },
  {
    path: 'usuarios',
    loadComponent: () =>
      import('./usuarios/lista/lista.component').then((c) => c.ListaComponent),
  },
  {
    path: 'usuarios/nuevo',
    loadComponent: () =>
      import('./usuarios/formulario/formulario.component').then(
        (c) => c.FormularioComponent,
      ),
  },
  {
    path: 'usuarios/:id/editar',
    loadComponent: () =>
      import('./usuarios/formulario/formulario.component').then(
        (c) => c.FormularioComponent,
      ),
  },
];
