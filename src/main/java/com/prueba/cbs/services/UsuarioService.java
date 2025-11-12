package com.prueba.cbs.services;

import com.prueba.cbs.dto.request.UsuarioRequest;
import com.prueba.cbs.dto.response.UsuarioResponse;
import com.prueba.cbs.models.Usuario;

import java.util.List;

public interface UsuarioService {
    UsuarioResponse crearUsuario(UsuarioRequest request);
    List<Usuario> listarUsuarios();
    Usuario buscarPorId(Long id);
}
