
package persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import modelo.Membro;
import modelo.Paroquia;

public class ParoquiaDao {

    // CREATE
    public static boolean salvar(Paroquia p) {

        File dir = new File(Arquivos.raizParoquias);

        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(
                        Arquivos.raizParoquias + p.getId() + ".txt"))) {

            out.writeObject(p);

            return true;

        } catch (IOException e) {
            System.out.println("Falha ao salvar a paróquia!");
            e.printStackTrace();
            return false;
        }
    }

    // READ
    public static List<Paroquia> listar() {

        List<Paroquia> paroquias = new ArrayList<Paroquia>();

        File dir = new File(Arquivos.raizParoquias);

        if (!dir.exists()) {
            dir.mkdirs();
        }

        String[] arquivos = dir.list();

        if (arquivos == null) {
            throw new IllegalStateException(
                    "Não foi possível acessar a pasta de paróquias!");
        }

        for (String arquivo : arquivos) {

            if (arquivo.endsWith(".txt")) {
                Paroquia p = leArquivoParoquia(arquivo);
                paroquias.add(p);
            }
        }

        return paroquias;
    }

    // LEITURA DO ARQUIVO
    private static Paroquia leArquivoParoquia(String arquivo) {

        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(
                        Arquivos.raizParoquias + arquivo))) {

            return (Paroquia) in.readObject();

        } catch (IOException | ClassNotFoundException | ClassCastException e) {

            throw new IllegalStateException(
                    "Erro ao ler o arquivo: " + arquivo, e);
        }
    }

    // UPDATE
    public static boolean atualizar(Paroquia p) {

        File arquivo = new File(
                Arquivos.raizParoquias + p.getId() + ".txt");

        if (!arquivo.exists()) {
            System.out.println("Paróquia não encontrada!");
            return false;
        }

        return salvar(p);
    }

    // DELETE
    public static boolean excluir(Paroquia p) {

        File arquivo = new File(
                Arquivos.raizParoquias + p.getId() + ".txt");

        if (!arquivo.exists()) {
            System.out.println("Paróquia não encontrada!");
            return false;
        }

        if (arquivo.delete()) {
            System.out.println("Paróquia excluída com sucesso!");
            return true;
        }

        System.out.println("Erro ao excluir a paróquia!");

        return false;
    }

    public static Paroquia buscarId(int id) {
        File arquivo = new File(Arquivos.raizParoquias + id + ".txt");
        if (!arquivo.exists()) {
            System.out.println("Paroquia não encontrado!");
            return null;
        }

        return leArquivoParoquia(id + ".txt");
    }

    public static Paroquia buscarCidade(String cidade) {
        for (Paroquia p : listar()) {
            if (p.getCidade().equalsIgnoreCase(cidade.trim())) {
                return p;
            }
        }
        System.out.println("Paroquia não encontrado!");
        return null;
    }
}
