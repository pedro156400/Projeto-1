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

public class MembroDao {

    public static boolean excluir(Membro m) {
        File arquivo = new File(
                Arquivos.raizMembros + m.getId() + ".txt");

        if (!arquivo.exists()) {
            System.out.println("Membro não encontrado!");
            return false;
        }

        if (arquivo.delete()) {
            System.out.println("Membro excluído com sucesso!");
            return true;
        }

        System.out.println("Não foi possível excluir o membro!");
        return false;
    }

    public static boolean atualizar(Membro m) {
        File arquivo = new File(
                Arquivos.raizMembros + m.getId() + ".txt");

        if (!arquivo.exists()) {
            System.out.println("Membro não encontrado!");
            return false;
        }

        return salvar(m);
    }

    public static boolean salvar(Membro m) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream(
                            Arquivos.raizMembros + m.getId() + ".txt"));
            out.writeObject(m);// grava no arquivo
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

    public static List<Membro> listar() {

        List<Membro> membros = new ArrayList<Membro>();

        File dir = new File(Arquivos.raizMembros);

        if (!dir.exists()) {
            dir.mkdirs();
        }

        String[] arquivos = dir.list();

        if (arquivos == null) {
            throw new IllegalStateException(
                    "Não foi possível acessar a pasta de membros!");
        }

        for (String arquivo : arquivos) {

            if (arquivo.endsWith(".txt")) {
                Membro m = leArquivoMembro(arquivo);
                membros.add(m);
            }
        }

        return membros;
    }

    private static Membro leArquivoMembro(String arquivo) {
        Membro m = new Membro();
        try {
            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(Arquivos.raizMembros + arquivo));
            try {
                m = (Membro) in.readObject();
            } catch (ClassNotFoundException e) {
                System.out.println("Classe não encontrada!");
                e.printStackTrace();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Falha ao acessar o arquivo");
            e.printStackTrace();
        }
        return m;
    }
    private static Membro buscarId (int id) {
        File arquivo = new File(Arquivos.raizMembros + id + ".txt");
        if (!arquivo.exists()) {
            System.out.println("Membro não encontrado!");
            return null;
        }
        return leArquivoMembro(id + ".txt");
    }
    private static Membro buscarNome(String nome) {
        for (Membro m : listar()) {
            if (m.getNome().equals(nome)) {
                return m;
            }
        }
        System.out.println("Membro não encontrado!");
        return null;
    
    }
}
