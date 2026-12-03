
package modelo;

import java.io.Serializable;

import persistencia.PastoralDao;

public class Pastoral implements Serializable {

    private int id;
    private String nome;
    private String descricao;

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia!");
        }
        this.descricao = descricao.trim();
    }

    public static int gerarIdPastoral() {
        int maiorId = 0;

        for (Pastoral p : PastoralDao.listar()) {
            if (p.getId() > maiorId) {
                maiorId = p.getId();
            }
        }

        return maiorId + 1;
    }

    @Override
    public String toString() {
        return "Pastoral [Id=" + id + ", nome=" + nome
                + ", descricao=" + descricao + "]";
    }
}
