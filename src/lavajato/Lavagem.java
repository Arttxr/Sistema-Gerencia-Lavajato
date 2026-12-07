package lavajato;

import java.util.Objects;

/** Entidade principal: uma lavagem de moto. Identidade = placa. */
public class Lavagem extends Servico {
    private String placa;
    private String proprietario;
    private String modelo;

    public Lavagem(String placa, String proprietario, String modelo, String tipoLavagem, double preco) {
        super(tipoLavagem, preco);
        this.placa = placa.toUpperCase();
        this.proprietario = proprietario;
        this.modelo = modelo;
    }

    public String getPlaca() { return placa; }
    public String getProprietario() { return proprietario; }
    public String getModelo() { return modelo; }

    /** Linha gravada no arquivo texto (campos separados por ;). */
    public String toLinha() {
        return placa + ";" + proprietario + ";" + modelo + ";" + getNome() + ";" + getPreco();
    }

    // Req. 1: critério de comparação = placa
    @Override
    public int hashCode() {
        return Objects.hash(placa);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Lavagem outra = (Lavagem) obj;
        return Objects.equals(placa, outra.placa);
    }

    @Override
    public String toString() {
        return "Placa: " + placa + " | Dono: " + proprietario + " | Moto: " + modelo
                + " | Serviço: " + super.toString();
    }
}
