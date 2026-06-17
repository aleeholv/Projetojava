package model;

import exeptions.ArquivoNaoEncontradoException;
import interfaces.Persistivel;

import java.io.*;
import java.nio.file.*;

public class PersistenciaDados implements Persistivel, Serializable {

    private static final long serialVersionUID = 1L;
    private static final String PASTA = "dados/";

    public void salvarArquivo(String nomeArquivo, String conteudo) throws ArquivoNaoEncontradoException {
        try {
            Files.createDirectories(Paths.get(PASTA)); // cria pasta se não existir
            FileWriter writer = new FileWriter(PASTA + nomeArquivo);
            writer.write(conteudo);
            writer.close();
        } catch (IOException e) {
            throw new ArquivoNaoEncontradoException("Erro ao salvar: " + nomeArquivo);
        }
    }

    public String carregarArquivo(String nomeArquivo) throws ArquivoNaoEncontradoException {
        Path caminho = Paths.get(PASTA + nomeArquivo);

        // Verifica se o arquivo existe antes de tentar ler
        if (!Files.exists(caminho)) {
            throw new ArquivoNaoEncontradoException("Arquivo não encontrado: " + nomeArquivo);
        }

        try {
            return new String(Files.readAllBytes(caminho));
        } catch (IOException e) {
            throw new ArquivoNaoEncontradoException("Erro ao ler: " + nomeArquivo);
        }
    }

    @Override
    public void salvar() {
        System.out.println("Persistência: salvar chamado.");
    }

    @Override
    public void carregar() {
        System.out.println("Persistência: carregar chamado.");
    }
}