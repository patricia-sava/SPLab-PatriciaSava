package ro.uvt.mixologylab.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.mixologylab.models.TastingNote;

import java.util.List;

@Repository
public interface TastingNoteRepository extends JpaRepository<TastingNote, Long> {
    List<TastingNote> findByCocktailId(Long cocktailId);
}