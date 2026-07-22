import { Component, inject, OnInit, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import { Usuario } from '../usuario.model';
import { UsuarioService } from '../usuario.service';

@Component({
  selector: 'app-formulario',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './formulario.component.html',
  styleUrl: './formulario.component.css',
})
export class FormularioComponent implements OnInit {
  private fb = inject(FormBuilder);
  private usuarioService = inject(UsuarioService);
  private route = inject(ActivatedRoute);
  private router = inject(Router);

  id?: number;
  esEdicion = false;
  error = signal('');

  form = this.fb.group({
    nombre: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    password: ['', Validators.required],
    telefono: [''],
  });

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.id = +idParam;
      this.esEdicion = true;
      this.usuarioService.obtener(this.id).subscribe({
        next: (usuario) => this.form.patchValue(usuario),
        error: (err: HttpErrorResponse) => this.error.set(err.message),
      });
    }
  }

  guardar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.error.set('');

    const usuario = structuredClone(this.form.value) as Usuario;
    if (this.esEdicion && !usuario.password) {
      delete usuario.password;
    }

    const request = this.esEdicion
      ? this.usuarioService.actualizar(this.id!, usuario)
      : this.usuarioService.crear(usuario);

    request.subscribe({
      next: () => this.router.navigate(['/usuarios']),
      error: (err: HttpErrorResponse) => {
        if (err.status === 0) {
          this.error.set('No se pudo conectar con el servidor');
        } else {
          const body = typeof err.error === 'object' ? JSON.stringify(err.error) : err.error;
          this.error.set(`Error ${err.status}: ${body || err.message}`);
        }
      },
    });
  }
}
