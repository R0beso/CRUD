import { Component, inject, OnInit, signal } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { RouterLink } from '@angular/router';
import { UsuarioService } from '../usuario.service';
import { Usuario } from '../usuario.model';

@Component({
  selector: 'app-lista',
  imports: [RouterLink],
  templateUrl: './lista.component.html',
  styleUrl: './lista.component.css',
})
export class ListaComponent implements OnInit {
  private usuarioService = inject(UsuarioService);
  usuarios = signal<Usuario[]>([]);
  error = signal('');

  ngOnInit(): void {
    this.cargarUsuarios();
  }

  cargarUsuarios(): void {
    this.error.set('');
    this.usuarioService.listar().subscribe({
      next: (data) => {
        this.usuarios.set(data);
      },
      error: (err: HttpErrorResponse) => {
        this.error.set(`Error al cargar usuarios: ${err.message}`);
      },
    });
  }

  eliminar(id: number): void {
    if (confirm('¿Eliminar este usuario?')) {
      this.usuarioService.eliminar(id).subscribe({
        next: () => this.cargarUsuarios(),
        error: (err: HttpErrorResponse) => {
          this.error.set(`Error al eliminar: ${err.message}`);
        },
      });
    }
  }
}
