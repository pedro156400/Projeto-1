
package modelo;

import java.io.Serializable;

import persistencia.ParoquiaDao;

public class Paroquia implements Serializable {

    private int id;
    private String nome;
    private String cidade;
    private String telefone;
    private String sacerdote;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID deve ser maior que zero!");
        }
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio!");
        }
        this.nome = nome.trim();
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        if (cidade == null || cidade.trim().isEmpty()) {
            throw new IllegalArgumentException("Cidade não pode ser vazia!");
        }
        this.cidade = cidade.trim();
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || !telefone.matches("[0-9()\\s-]+")) {
            throw new IllegalArgumentException("Telefone inválido!");
        }

        String numeros = telefone.replaceAll("\\D", "");

        if (numeros.length() != 10 && numeros.length() != 11) {
            throw new IllegalArgumentException("Telefone inválido!");
        }

        if (!numeros.startsWith("62") && !numeros.startsWith("64")) {
            throw new IllegalArgumentException("DDD deve ser 62 ou 64!");
        }

        this.telefone = telefone.trim();
    }

    public String getSacerdote() {
        return sacerdote;
    }

    public void setSacerdote(String sacerdote) {
        if (sacerdote == null || sacerdote.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nome do sacerdote não pode ser vazio!");
        }
        this.sacerdote = sacerdote.trim();
    }

    @Override
    public String toString() {
        return "Paroquia [nome=" + nome + ", cidade=" + cidade
                + ", telefone=" + telefone + ", sacerdote=" + sacerdote + "]";
    }
}
