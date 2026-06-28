package com.crud.service;

import com.crud.dto.UsuarioDto;
import com.crud.dto.UsuarioResponseDto;
import com.crud.model.EstadoUsuario;
import com.crud.model.Usuario;
import com.crud.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<UsuarioResponseDto> listarTodos() {
        return usuarioRepository.findByEstadoNot(EstadoUsuario.ELIMINADO)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public UsuarioResponseDto buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        return toResponseDto(usuario);
    }

    @Transactional
    public UsuarioResponseDto crear(UsuarioDto dto) {
        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Ya existe un usuario con el email: " + dto.getEmail());
        }
        Usuario usuario = Usuario.builder()
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .telefono(dto.getTelefono())
                .build();
        usuario = usuarioRepository.save(usuario);
        return toResponseDto(usuario);
    }

    @Transactional
    public UsuarioResponseDto actualizar(Long id, UsuarioDto dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(dto.getPassword());
        usuario.setTelefono(dto.getTelefono());
        usuario = usuarioRepository.save(usuario);
        return toResponseDto(usuario);
    }

    @Transactional
    public UsuarioResponseDto cambiarEstado(Long id, EstadoUsuario nuevoEstado) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        usuario.setEstado(nuevoEstado);
        usuario = usuarioRepository.save(usuario);
        return toResponseDto(usuario);
    }

    private UsuarioResponseDto toResponseDto(Usuario usuario) {
        return UsuarioResponseDto.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .telefono(usuario.getTelefono())
                .fechaCreacion(usuario.getFechaCreacion())
                .estado(usuario.getEstado())
                .build();
    }
}
