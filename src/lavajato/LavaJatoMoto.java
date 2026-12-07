package lavajato;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/** guarda as lavagens em um ArrayList. */
public class LavaJatoMoto implements OperacoesLavaJato {
    private final List<Lavagem> lavagens = new ArrayList<>();

    @Override
    public void cadastrar(Lavagem lavagem) throws LavagemException {
        if (lavagens.contains(lavagem)) { // usa equals (placa)
            throw new LavagemException("Já existe uma lavagem cadastrada para a placa " + lavagem.getPlaca());
        }
        lavagens.add(lavagem);
    }

    @Override
    public Lavagem pesquisarPorPlaca(String placa) throws LavagemException {
        for (Lavagem l : lavagens) {
            if (l.getPlaca().equalsIgnoreCase(placa)) return l;
        }
        throw new LavagemException("Nenhuma lavagem encontrada para a placa " + placa);
    }

    @Override
    public List<Lavagem> pesquisarPorProprietario(String nome) {
        List<Lavagem> achadas = new ArrayList<>();
        for (Lavagem l : lavagens) {
            if (l.getProprietario().toLowerCase().contains(nome.toLowerCase())) achadas.add(l);
        }
        return achadas;
    }

    @Override
    public void remover(String placa) throws LavagemException {
        Lavagem l = pesquisarPorPlaca(placa); // lança exceção se não existir
        lavagens.remove(l);
    }

    @Override
    public List<Lavagem> listarTodas() {
        return new ArrayList<>(lavagens);
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Lavagem l : lavagens) total += l.getPreco();
        return total;
    }

    /** Lê o arquivo texto linha a linha: placa;dono;modelo;servico;preco */
    @Override
    public void carregarDados(String caminho) throws IOException {
        File arq = new File(caminho);
        if (!arq.exists()) return; // primeira execução: nada a carregar
        lavagens.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(arq))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.isBlank()) continue;
                String[] c = linha.split(";");
                if (c.length < 5) continue; // ignora linha mal formada
                lavagens.add(new Lavagem(c[0], c[1], c[2], c[3], Double.parseDouble(c[4])));
            }
        }
    }

    /** Grava todas as lavagens, uma por linha. */
    @Override
    public void salvarDados(String caminho) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
            for (Lavagem l : lavagens) {
                bw.write(l.toLinha());
                bw.newLine();
            }
        }
    }
}
