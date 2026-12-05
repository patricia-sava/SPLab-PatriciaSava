package ro.uvt.mixologylab.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.uvt.mixologylab.models.Cocktail;
import ro.uvt.mixologylab.models.TastingNote;
import ro.uvt.mixologylab.services.CocktailService;

import java.util.List;
import java.util.Map;

@RestController //fiecare metodă returnează date JSON direct în răspunsul HTTP
@RequestMapping("/api/cocktails") //toate rutele din această clasă încep cu /api/cocktails
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CocktailController {

    private final CocktailService cocktailService;

    @GetMapping
    public List<Cocktail> getAllCocktails() {
        return cocktailService.getAllCocktails();
    }

    @GetMapping("/{id}") //extrage nr din URL
    public Cocktail getCocktailById(@PathVariable Long id) {
        return cocktailService.getCocktailById(id);
    }

    @GetMapping("/{id}/stats")
    public Map<String, Object> getCocktailStats(@PathVariable Long id) {
        return cocktailService.getCocktailStats(id);
    }

    @PostMapping
    //@RequestBody transformă JSON-ul trimis de client într-un obiect Java
    public ResponseEntity<Cocktail> createCocktail(@RequestBody Cocktail cocktail) {
        Cocktail saved = cocktailService.saveCocktail(cocktail);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCocktail(@PathVariable Long id) {
        cocktailService.deleteCocktail(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/notes")
    public List<TastingNote> getNotes(@PathVariable Long id) {
        return cocktailService.getNotesForCocktail(id);
    }

    @PostMapping("/{id}/notes")
    public ResponseEntity<TastingNote> addNote(@PathVariable Long id, @RequestBody TastingNote note) {
        TastingNote saved = cocktailService.addNoteToCocktail(id, note);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}