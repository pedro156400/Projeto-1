
package modelo;

import java.io.Serializable;

import persistencia.MembroDao;

public class Membro implements Serializable {

    private int id;
    private String nome;
    private String telefone;
    private String email;
    private Pastoral pastoral;
    private String funcao;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null ||
                !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("E-mail inválido!");
        }

        this.email = email.trim();
    }

    public Pastoral getPastoral() {
        return pastoral;
    }

    public void setPastoral(Pastoral pastoral) {
        if (pastoral == null) {
            throw new IllegalArgumentException("Pastoral inválida!");
        }

        this.pastoral = pastoral;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        if (funcao == null) {
            throw new IllegalArgumentException("Função inválida!");
        }

        String f = funcao.trim();

        if (f.equalsIgnoreCase("Membro")) {
            this.funcao = "Membro";
        } else if (f.equalsIgnoreCase("Coordenador")) {
            this.funcao = "Coordenador";
        } else if (f.equalsIgnoreCase("Vice-coordenador")) {
            this.funcao = "Vice-coordenador";
        } else {
            throw new IllegalArgumentException(
                    "Função deve ser Membro, Coordenador ou Vice-coordenador!");
        }

    }

    @Override
    public String toString() {
        return "Membro [id=" + id
                + ", nome=" + nome
                + ", telefone=" + telefone
                + ", email=" + email
                + ", pastoral=" + (pastoral != null ? pastoral.getNome() : "Sem pastoral")
                + ", funcao=" + funcao + "]";
    }
}
