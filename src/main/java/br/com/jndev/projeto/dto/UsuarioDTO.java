package br.com.jndev.projeto.dto;

import org.springframework.beans.BeanUtils;

import br.com.jndev.projeto.entity.UsuarioEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioDTO {

    private Long id;
    private String nome;
    private String login;
    private String senha;

    public UsuarioDTO(UsuarioEntity usuario) {
        BeanUtils.copyProperties(usuario, this);
    }

    public UsuarioDTO() {
    }

    

    

}
