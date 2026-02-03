package projetoSpring.screenmatch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import projetoSpring.screenmatch.Service.ConsumoAPI;
import projetoSpring.screenmatch.Service.ConverteDados;
import projetoSpring.screenmatch.model.DadosSerie;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoApi = new ConsumoAPI();
        var json = consumoApi.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=62b0c8be");
        System.out.println(json);
        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = conversor.obterDados(json,DadosSerie.class);
        System.out.println(dados);
    }
}
