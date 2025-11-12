package com.web.api.repository;

import com.web.api.handler.BusinessException;
import com.web.api.handler.CampoObrigatorioException;
import com.web.api.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepository {

    public void save(Usuario usuario) {
        if(usuario.getLogin()==null) {

            throw new CampoObrigatorioException("login");
        }
        if(usuario.getPassword()==null) {
            throw new CampoObrigatorioException("password");
        }
        if (usuario.getId() == null) {
            System.out.println("SAVE - Recebendo o usuario na camada de repositorio");
        } else {
            System.out.println("UPDATE - Recebendo o usuaario na camada de repositorio");

            System.out.println(usuario);
        }
    }

    public void deleteById(Integer id) {
        System.out.println(String.format("DELETE/id - Recebendo o id: %d para excluir um usuario" , id));
        System.out.println(id);
    }

    public List<Usuario> findAll() {
        System.out.println("LIST - Listando os usuario do sistema");
        List<Usuario> usuarios = new ArrayList<>();
        usuarios.add(new Usuario("password" , "Globin", 123));
        usuarios.add(new Usuario("masterpass", "Frank", 541));
        return usuarios;
    }

    public Usuario  findById(Integer id){
        System.out.println(String.format("FIND/id - Recebemos o id: %d para localizar um usuario"));
        return new Usuario("password" , "Globin" , 123);
    }
    public Usuario findByUsername(String username){
        System.out.println(String.format("FIND/username - Recebendo o username: %s para localizar um usuario"));
        return new Usuario("password" , "Globin", 541);
    }

}
