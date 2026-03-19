package br.com.thnocard.gof_java.repository;

import br.com.thnocard.gof_java.handler.BusinessExcepter;
import br.com.thnocard.gof_java.model.Users;
import org.apache.catalina.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    // Metodo de Salvar as informações
    public void save(Users user) {
        if(user.getUsername()==null)
            throw new BusinessExcepter("O Campo 'username' é obrigatório!");

        if(user.getIdUser()==null)
            System.out.println("SAVE ---- Recebendo o(a) usuário(a) na camada 'Repository'.");
        else
            System.out.println("UPDATE ---- o(a) usuário(a) na camada 'Repository'.");

        System.out.println(user);
    }

    // Metodo de exlcusão de Usuários via "id".
    public void deleteById(Integer idUser) {
        System.out.println(String.format("DELETE / id - Recebndo o id: %d para excluir um(a) usuário(a).", idUser));
        System.out.println(idUser);
    }

    public List<Users> findAll() {
        System.out.println("LIST - Listando os(as) usuários(as) do sistema");
        List<Users> users = new ArrayList<>();
        users.add(new Users("thnocard", "patajos2260"));
        users.add(new Users("japinha-itape", "wrench2012"));
        return users;
    }

    public Users findById(Integer idUser) {
        System.out.println(String.format("FIND / id - Recebendo o id ' %s ' para localizar um(a) usuário(a).", idUser));
        return new Users("thnocard", "patajos2260");
    }

    public Users findByUsername(String username) {
        System.out.println(String.format("FIND / username - Recebendo o(a) username ' %s ' para localizar um(a) usuário(a).", username));
        return new Users("thnocard", "patajos2260");
    }

}