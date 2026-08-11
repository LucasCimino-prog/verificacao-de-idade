package Service;

import Model.Pessoa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PessoaServiceTest {

    private Pessoa adulto;
    private Pessoa naoAdulto;
    private PessoaService pessoaService;

    @BeforeEach
    public void setUp(){
        adulto = new Pessoa(18);
        naoAdulto = new Pessoa(15);
        pessoaService = new PessoaService();
    }

    @Test
    @DisplayName("A pessoa não é adulta quando a idade é menor que 18")
    void pessoaAdulto_RetornaFalse_QuandoAIdadeEMenorQue18() {
        assertFalse(pessoaService.pessoaAdulto(naoAdulto));
    }

    @Test
    @DisplayName("A pessoa é adulta quando a idade é maior ou igual que 18")
    void pessoaAdulto_RetornaTrue_QuandoAIdadeEMaiorOuIgualQue18() {
        assertTrue(pessoaService.pessoaAdulto(adulto));
    }

    @Test
    @DisplayName("Retorna uma mensagem throw NullPointerException qual a pessoa é null")
    void pessoaAdulto_RetornaThrowException_QuandoAPessoaENull() {
        assertThrows(IllegalArgumentException.class, () -> pessoaService.pessoaAdulto(null), "Pessoa não pode ser null");
    }

    @Test
    @DisplayName("Retorna uma lista com apenas adultos")
    void pessoaAdulto_RetornaUmaListaComSoAdultos_QuandoAPessoaAdultoPassou() {
        Pessoa pessoa1 = new Pessoa(18);
        Pessoa pessoa2 = new Pessoa(15);
        Pessoa pessoa3 = new Pessoa(22);
        List<Pessoa> listaPessoa = List.of(pessoa1, pessoa2, pessoa3);
        assertEquals(2, pessoaService.pessoaAdulto_RetornaLista(listaPessoa).size());
    }
}