package com.starbucks.appstarbucks.Controllers;

import com.starbucks.appstarbucks.Models.Usuario;
import com.starbucks.appstarbucks.Services.UsuarioService;

import org.hibernate.id.IntegralDataTypeHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;  

@Service
@RequestMapping("api/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.ObtenerTodos();
    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return usuarioService.guardar(usuario);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Integer id, @RequestBody Usuario usuarioDatos) {
        Usuario usuarioExistente = usuarioService.obtenerPorId(id);
        if (usuarioExistente != null) {
            usuarioExistente.setNombres(usuarioDatos.getNombres());
            usuarioExistente.setApellidos(usuarioDatos.getApellidos());
            usuarioExistente.setCorreo(usuarioDatos.getCorreo());
            return usuarioService.guardar(usuarioExistente);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        usuarioService.eliminar(id);

        return "Usuario eliminado correctamente";
    }
    
}
