package Service;

import Model.Pessoa;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PessoaService {
    public boolean pessoaAdulto(Pessoa pessoa){
        //Objects.requireNonNull(pessoa, "Pessoa não pode ser null");
        if(pessoa == null){
            throw new IllegalArgumentException();
        }
        return pessoa.getIdade() >= 18;
    }

    public List<Pessoa> pessoaAdulto_RetornaLista(List<Pessoa> listaPessoa){
        return listaPessoa.stream().filter(this::pessoaAdulto).collect(Collectors.toList());
    }
}
