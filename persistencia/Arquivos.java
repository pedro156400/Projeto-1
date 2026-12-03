package persistencia;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Arquivos {
	public static String raiz = "./salvos/";
	public static String raizMembros = raiz + "membros/";
	public static String raizParoquias = raiz + "paroquias/";
	public static String raizPastorais = raiz + "pastoral/";
	public static String raizIds = raiz + "ids/";
	public static String idMembro = raizIds + "idmembros.txt";
	public static String idParoquias = raizIds + "idparoquias.txt";
	public static String idPastorais = raizIds + "idpastoral.txt";

	public static void resetarInicializarAgenda() {
		File dir = new File(raiz);
		if (dir.isDirectory()) {
			excluirDiretorio(raiz);
		}
		dir = new File(raiz);
		dir.mkdir();// criou a raiz;

		dir = new File(raizMembros);
		dir.mkdir();// criou raiz contatos

		dir = new File(raizParoquias);
		dir.mkdir();

		dir = new File(raizPastorais);
		dir.mkdir();

		dir = new File(raizIds);
		dir.mkdir();

		gravarId("membros", 0);
		gravarId("paroquias", 0);
		gravarId("pastoral", 0);
	}

	public static void incrementaId(String nome) {
		int id = lerId(nome);
		id++;
		gravarId(nome, id);
	}

	public static void gravarId(String nome, int i) {
		PrintWriter print;
		try {
			print = new PrintWriter(new FileWriter(raizIds + "id" + nome + ".txt"));
			print.print(i);
			print.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static int lerId(String nome) {
		File arquivo = new File(raizIds + "id" + nome + ".txt");
		Scanner sc;
		try {
			sc = new Scanner(arquivo);
			return sc.nextInt();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return -1;
	}

	public static boolean excluirDiretorio(String nomeDir) {
		File dir = new File(nomeDir);
		String men = "";
		if (dir.isDirectory()) {
			if (dir.delete()) {
				men = dir.getName() + "Excluído com sucesso!";
			} else {
				if (excluirFilhos(dir)) {
					men = dir.getName() + " - Excluido com Sucesso!";
				} else {
					men = "Falha na exclusão de " + dir.getName();
					return false;
				}
			}
			System.out.println(men);
		}
		return true;
	}

	private static boolean excluirFilhos(File dir) {
		if (dir.isDirectory()) {
			String[] arquivos = dir.list();
			for (int i = 0; i < arquivos.length; i++) {
				boolean sucesso = excluirFilhos(new File(dir, arquivos[i]));
				if (sucesso) {
					System.out.println("Excluído: " + arquivos[i]);
				} else {
					System.out.println("Não pode ser excluído:" + arquivos[i]);
					return false;
				}
			}
		}
		return dir.delete();
	}
}
