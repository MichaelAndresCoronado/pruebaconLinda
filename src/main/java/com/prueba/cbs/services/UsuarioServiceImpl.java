package com.prueba.cbs.services;

import com.prueba.cbs.dto.request.UsuarioRequest;
import com.prueba.cbs.dto.response.UsuarioResponse;
import com.prueba.cbs.models.Usuario;
import com.prueba.cbs.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UsuarioResponse crearUsuario(UsuarioRequest request) {
        Usuario nuevo = Usuario.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                .build();
        usuarioRepository.save(nuevo);
        return new UsuarioResponse("Usuario creado correctamente", "OK");
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException("Usuario no encontrado con id: " + id));
    }
}

}


