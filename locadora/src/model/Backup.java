package model;

import exeptions.ArquivoNaoEncontradoException;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Backup implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final String PASTA_DADOS  = "dados/";
    private static final String PASTA_BACKUP = "backup/";

    private static final String[] ARQUIVOS = {
            "clientes.json", "filmes.json", "categorias.json", "locacoes.json"
    };


    public void fazerBackup() throws ArquivoNaoEncontradoException {
        try {
            Files.createDirectories(Paths.get(PASTA_BACKUP));

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            for (String arquivo : ARQUIVOS) {
                Path origem  = Paths.get(PASTA_DADOS + arquivo);
                Path destino = Paths.get(PASTA_BACKUP + timestamp + "_" + arquivo);

                if (Files.exists(origem)) {
                    Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("Backup feito: " + destino);
                }
            }
        } catch (IOException e) {
            throw new ArquivoNaoEncontradoException("Erro ao fazer backup.");
        }
    }


    public void recuperarBackup(String nomeArquivoBackup) throws ArquivoNaoEncontradoException {
        try {
            Path origem  = Paths.get(PASTA_BACKUP + nomeArquivoBackup);

            String nomeOriginal = nomeArquivoBackup.replaceAll("^\\d{8}_\\d{6}_", "");
            Path destino = Paths.get(PASTA_DADOS + nomeOriginal);

            Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Backup recuperado: " + nomeOriginal);

        } catch (IOException e) {
            throw new ArquivoNaoEncontradoException("Backup não encontrado: " + nomeArquivoBackup);
        }
    }
}