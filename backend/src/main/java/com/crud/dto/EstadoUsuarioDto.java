package com.crud.dto;

import com.crud.model.EstadoUsuario;
import jakarta.validation.constraints.NotNull;

public class EstadoUsuarioDto {

    @NotNull
    private EstadoUsuario estado;

    public EstadoUsuarioDto() {}

    public EstadoUsuarioDto(EstadoUsuario estado) {
        this.estado = estado;
    }

    public EstadoUsuario getEstado() { return estado; }
    public void setEstado(EstadoUsuario estado) { this.estado = estado; }
}
