package com.crud.dto;

import com.crud.model.EstadoUsuario;

import java.time.LocalDateTime;

public class UsuarioResponseDto {

    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private LocalDateTime fechaCreacion;
    private EstadoUsuario estado;

    public UsuarioResponseDto() {}

    public UsuarioResponseDto(Long id, String nombre, String email, String telefono,
                              LocalDateTime fechaCreacion, EstadoUsuario estado) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public EstadoUsuario getEstado() { return estado; }
    public void setEstado(EstadoUsuario estado) { this.estado = estado; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String nombre;
        private String email;
        private String telefono;
        private LocalDateTime fechaCreacion;
        private EstadoUsuario estado;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder nombre(String nombre) { this.nombre = nombre; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder telefono(String telefono) { this.telefono = telefono; return this; }
        public Builder fechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; return this; }
        public Builder estado(EstadoUsuario estado) { this.estado = estado; return this; }

        public UsuarioResponseDto build() {
            return new UsuarioResponseDto(id, nombre, email, telefono, fechaCreacion, estado);
        }
    }
}
