package lavajato;

import java.io.IOException;
import java.util.List;

/** interface com as operações principais. */
public interface OperacoesLavaJato {
    void cadastrar(Lavagem lavagem) throws LavagemException;
    Lavagem pesquisarPorPlaca(String placa) throws LavagemException;
    List<Lavagem> pesquisarPorProprietario(String nome);
    void remover(String placa) throws LavagemException;
    List<Lavagem> listarTodas();
    double calcularTotal();
    void carregarDados(String caminho) throws IOException;
    void salvarDados(String caminho) throws IOException;
}
