package model;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class LogSistema implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final String ARQUIVO_LOG = "dados/logs.txt";


    public void registrar(String mensagem) {
        try {
            FileWriter writer = new FileWriter(ARQUIVO_LOG, true); // true = append
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
            writer.write("[" + timestamp + "] " + mensagem + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Erro ao registrar log: " + e.getMessage());
        }
    }


    public void logClienteCadastrado(String nome) {
        registrar("Cliente cadastrado: " + nome);
    }

    public void logFilmeRemovido(String titulo) {
        registrar("Filme removido: " + titulo);
    }

    public void logLocacaoRealizada(String cliente, String filme) {
        registrar("Locação realizada — Cliente: " + cliente + " | Filme: " + filme);
    }

    public void logErro(String erro) {
        registrar("ERRO: " + erro);
    }
}