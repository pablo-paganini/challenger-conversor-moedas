package moedas.conversor.challenger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorMoedas {
    private String codigoBase;
    private String codigoDestino;
    private double valorCodigoBase;

    public Moeda converte(int conversao, double valor) throws IOException, InterruptedException {
        if(conversao == 1 || conversao == 3 || conversao == 5) {
            this.codigoBase = "USD";
            switch(conversao) {
                case 1:
                    this.codigoDestino = "ARS";
                    break;
                case 3:
                    this.codigoDestino = "BRL";
                    break;
                case 5:
                    this.codigoDestino = "COP";
            }
        }
        else if(conversao == 2 || conversao == 4 || conversao == 6) {
            this.codigoDestino = "USD";
            switch(conversao) {
                case 2:
                    this.codigoBase = "ARS";
                    break;
                case 4:
                    this.codigoBase = "BRL";
                    break;
                case 6:
                    this.codigoBase = "COP";
                    break;
            }
        }
        valorCodigoBase = valor;

        String url = "https://v6.exchangerate-api.com/v6/e662cffcf1f3a9ba5329c8c0/pair/"
                + codigoBase + "/" + codigoDestino + "/" + valorCodigoBase;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url)).build();
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        String json = response.body();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.fromJson(json, Moeda.class);
    }
}

