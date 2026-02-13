package projetoSpring.screenmatch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projetoSpring.screenmatch.model.Serie;

public interface SerieRepository extends JpaRepository<Serie, Long> {
}
