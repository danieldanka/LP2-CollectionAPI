import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LeitorCSV {

    public static List<Precipitacao> lerDados(String caminhoArquivo) {
        List<Precipitacao> dados = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha = br.readLine(); // Pula a primeira linha (cabeçalho: id;valor;data;posto)

            while ((linha = br.readLine()) != null) {
                // O separador no seu arquivo é o ponto e vírgula
                String[] colunas = linha.split(";");

                // Verifica se a linha tem pelo menos as 3 primeiras colunas necessárias
                if(colunas.length >= 3) {
                    try {
                        // Coluna índice 1 é o valor, índice 2 é a data
                        double valor = Double.parseDouble(colunas[1].trim());
                        LocalDate data = LocalDate.parse(colunas[2].trim(), formatter);

                        dados.add(new Precipitacao(data, valor));
                    } catch (Exception e) {
                        // Ignora linhas que porventura estejam mal formatadas ou vazias
                        System.err.println("Erro ao converter linha: " + linha);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo CSV: " + e.getMessage());
        }

        return dados;
    }
}