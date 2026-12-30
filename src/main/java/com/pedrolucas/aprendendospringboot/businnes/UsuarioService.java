package com.pedrolucas.aprendendospringboot.businnes;


import com.pedrolucas.aprendendospringboot.infrastructure.entity.Usuario;
import com.pedrolucas.aprendendospringboot.infrastructure.exceptions.ConflictException;
import com.pedrolucas.aprendendospringboot.infrastructure.exceptions.ResourceNotFoundException;
import com.pedrolucas.aprendendospringboot.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {


    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    /* repassa o objeto usuariodiretamente para o repositório ( usuarioRepository.save) gravar no banco de dados, sem aplicar nenhuma lógica, validação ou restrição do seu sistema.*/
    /*excessão de conflito - usuario tentar cadastrar o mesmo email pra outro usuario */

    public Usuario salvaUsuario(Usuario usuario) {
        try {
            emailExistente(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return usuarioRepository.save(usuario);
        } catch (ConflictException e) {
            throw new ConflictException("Email já cadastrado" + e.getCause());
        }
    }

    public void emailExistente(String email) {
        try {
             boolean existe =  verificaEmailExistente(email);
             if(existe){
                 throw new ConflictException("Email já cadastrado "+email);
             }
        } catch (ConflictException e) {
            throw new RuntimeException("Email já cadastrado " +e.getCause());
        }
    }

    public boolean verificaEmailExistente(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public Usuario buscaUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("Email não encontrado" + email));
    }

    public void  deleteUsuarioPorEmail(String email) {
        usuarioRepository.deleteByEmail(email);


    }

}
