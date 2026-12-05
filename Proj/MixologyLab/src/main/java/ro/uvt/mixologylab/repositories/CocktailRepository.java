package ro.uvt.mixologylab.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.mixologylab.models.Cocktail;

@Repository
public interface CocktailRepository extends JpaRepository<Cocktail, Long> {
}