//package projetoSpring.screenmatch;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import projetoSpring.screenmatch.principal.Principal;
//import projetoSpring.screenmatch.repository.SerieRepository;
//
//
//@SpringBootApplication
//public class ScreenmatchApplicationSemWeb implements CommandLineRunner {
//    @Autowired
//    private SerieRepository repositorio;
//
//	public static void main(String[] args) {
//		SpringApplication.run(ScreenmatchApplicationSemWeb.class, args);
//	}
//
//    @Override
//    public void run(String... args) throws Exception {
//        Principal principal = new Principal(repositorio);
//        principal.exibeMenu();
//
//
//    }
//}
