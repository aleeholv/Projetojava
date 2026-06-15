package model;

import model.Persistivel;
import model.ArquivoNaoEncontradoException;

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
        try {
            return new String(Files.readAllBytes(Paths.get(PASTA + nomeArquivo)));
        } catch (IOException e) {
            throw new ArquivoNaoEncontradoException("Arquivo não encontrado: " + nomeArquivo);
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