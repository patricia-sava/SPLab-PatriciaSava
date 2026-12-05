package ro.uvt.mixologylab.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.uvt.mixologylab.models.Cocktail;
import ro.uvt.mixologylab.models.TastingNote;
import ro.uvt.mixologylab.repositories.CocktailRepository;
import ro.uvt.mixologylab.repositories.TastingNoteRepository;
import ro.uvt.mixologylab.visitors.CocktailStatsVisitor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CocktailService {

    private final CocktailRepository cocktailRepository;
    private final TastingNoteRepository tastingNoteRepository;

    public List<Cocktail> getAllCocktails() {
        return cocktailRepository.findAll();
    }

    public Cocktail getCocktailById(Long id) {
        return cocktailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cocktail not found with id: " + id));
    }

    public Cocktail saveCocktail(Cocktail cocktail) {
        return cocktailRepository.save(cocktail);
    }

    public void deleteCocktail(Long id) {
        cocktailRepository.deleteById(id);
    }

    public Map<String, Object> getCocktailStats(Long id) {
        Cocktail cocktail = getCocktailById(id);
        CocktailStatsVisitor visitor = new CocktailStatsVisitor();
        cocktail.accept(visitor);

        Map<String, Object> stats = new HashMap<>();
        stats.put("cocktailId", cocktail.getId());
        stats.put("cocktailName", cocktail.getName());
        stats.put("totalVolumeMl", visitor.getTotalVolumeMl());
        stats.put("abvPercentage", visitor.getAbvPercentage());
        stats.put("totalPrepSeconds", visitor.getTotalPrepSeconds());
        stats.put("garnishesCount", visitor.getGarnishesCount());
        return stats;
    }

    public List<TastingNote> getNotesForCocktail(Long cocktailId) {
        return tastingNoteRepository.findByCocktailId(cocktailId);
    }

    public TastingNote addNoteToCocktail(Long cocktailId, TastingNote note) {
        Cocktail cocktail = getCocktailById(cocktailId);
        note.setCocktail(cocktail);
        return tastingNoteRepository.save(note);
    }
}