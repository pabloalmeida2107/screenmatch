package projetoSpring.screenmatch.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import projetoSpring.screenmatch.dto.EpisodioDTO;
import projetoSpring.screenmatch.dto.SerieDTO;
import projetoSpring.screenmatch.model.Categoria;
import projetoSpring.screenmatch.model.Serie;
import projetoSpring.screenmatch.repository.SerieRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SerieService {
    @Autowired
    private SerieRepository repositorio;

    public List<SerieDTO> obterSeries(){
        return converterDados(repositorio.findAll());
    }

    public List<SerieDTO> ObterTop5Series() {
        return converterDados(repositorio.findTop5ByOrderByAvaliacaoDesc());
    }

    public List<SerieDTO> converterDados(List<Serie> series){
        return series.stream()
                .map(s -> new SerieDTO(s.getId(),s.getTitulo(),s.getTotalTemporadas(),s.getAvaliacao(),s.getGenero(),s.getAtores(),s.getPoster(),s.getSinopse()))
                .collect(Collectors.toList());

    }

    public List<SerieDTO> obterLancamento() {
        return converterDados(repositorio.lancamentosMaisRecentes());
    }

    public SerieDTO obterPorId(Long id) {
        Optional<Serie> serie = repositorio.findById(id);

        if(serie.isPresent()){
            Serie s = serie.get();
            return new SerieDTO(s.getId(),s.getTitulo(),s.getTotalTemporadas(),s.getAvaliacao(),s.getGenero(),s.getAtores(),s.getPoster(),s.getSinopse());
        }

        return null;
    }

    public List<EpisodioDTO> obterTodasTemporadas(Long id) {
        Optional<Serie> serie = repositorio.findById(id);

        if(serie.isPresent()){
            Serie s = serie.get();
            return s.getEpisodios().stream()
                    .map(e-> new EpisodioDTO(e.getTemporada(),e.getNumero(),e.getTitulo()))
                    .collect(Collectors.toList());
        }

        return null;
    }

    public List<EpisodioDTO> obterTemporadasPorNumero(Long id, long numero) {
        return repositorio.obterEpisodiosPorTemporada(id,numero)
                .stream()
                .map(e-> new EpisodioDTO(e.getTemporada(),e.getNumero(),e.getTitulo()))
                .collect(Collectors.toList());
    }

    public List<SerieDTO> obterSeriesPorCategoria(String nomeGenero) {
        Categoria categoria = Categoria.fromPortugues(nomeGenero);
        return converterDados(repositorio.findByGenero(categoria));
    }
}
