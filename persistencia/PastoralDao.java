package persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import modelo.Membro;
import modelo.Pastoral;

public class PastoralDao {
    public static boolean salvar(Pastoral p) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream(
                            Arquivos.raizPastorais + p.getId() + ".txt"));
            out.writeObject(p);// grava no arquivo
            out.close();
        } catch (FileNotFoundException e) {
            System.out.println("arquivo não encontrado");
            e.printStackTrace();
            return false;
        } catch (IOException e) {
            System.out.println("Falha ao acessar o arquivo");
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public static List<Pastoral> listar() {
        List<Pastoral> pastorais = new ArrayList<Pastoral>();

        File dir = new File(Arquivos.raizPastorais);

        if (!dir.exists()) {
            dir.mkdirs();
        }

        String[] arquivos = dir.list();

        if (arquivos == null) {
            throw new IllegalStateException(
                    "Não foi possível acessar a pasta de pastorais!");
        }

        for (String arquivo : arquivos) {
            if (arquivo.endsWith(".txt")) {
                Pastoral p = leArquivoPastoral(arquivo);
                pastorais.add(p);
            }
        }

        return pastorais;
    }

    public static boolean atualizar(Pastoral p) {
        File arquivo = new File(
                Arquivos.raizPastorais + p.getId() + ".txt");

        if (!arquivo.exists()) {
            System.out.println("Pastoral não encontrada!");
            return false;
        }

        return salvar(p);
    }

    public static boolean excluir(Pastoral p) {
        File arquivo = new File(
                Arquivos.raizPastorais + p.getId() + ".txt");

        if (!arquivo.exists()) {
            System.out.println("Pastoral não encontrada!");
            return false;
        }

        if (arquivo.delete()) {
            System.out.println("Pastoral excluída com sucesso!");
            return true;
        } else {
            System.out.println("Falha ao excluir a pastoral!");
            return false;
        }
    }

    private static Pastoral leArquivoPastoral(String arquivo) {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(Arquivos.raizPastorais + arquivo))) {

            return (Pastoral) in.readObject();

        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new IllegalStateException("Erro ao ler o arquivo!", e);
        }
    }

    public static Pastoral buscarId(int id) {
        for (Pastoral p : listar()) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static Pastoral buscarNome(String nome) {
        for (Pastoral p : listar()) {
            if (p.getNome().equalsIgnoreCase(nome.trim())) {
                return p;
            }
        }
        return null;
    }
}
