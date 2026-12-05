package ro.uvt.mixologylab.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ro.uvt.mixologylab.models.*;
import ro.uvt.mixologylab.repositories.CocktailRepository;
import ro.uvt.mixologylab.repositories.TastingNoteRepository;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CocktailRepository cocktailRepository;
    private final TastingNoteRepository tastingNoteRepository;

    @Override
    public void run(String... args) {
        if (cocktailRepository.count() > 0) {
            return; //dacă există deja date în baza de date, nu le duplicăm
        }

        // Classic Mojito
        Cocktail mojito = new Cocktail();
        mojito.setName("Classic Mojito");
        mojito.setDescription("Răcoritor, citric și aromat cu mentă proaspătă.");
        mojito.setGlassType("Highball Glass");

        PrepStage mojitoBase = new PrepStage("Etapa 1: Baza aromatică", 1);
        LiquidIngredient limeJuice = new LiquidIngredient("Suc proaspăt de lime", 30, 0.0);
        MixAction muddle = new MixAction("Muddle", "Zdrobire ușoară a mentei cu lime", 15);

        mojitoBase.addElement(limeJuice);
        mojitoBase.addElement(muddle);

        PrepStage mojitoBuild = new PrepStage("Etapa 2: Construcția băuturii", 2);
        LiquidIngredient whiteRum = new LiquidIngredient("Rom alb cubanez", 50, 40.0);
        LiquidIngredient sodaWater = new LiquidIngredient("Apă minerală carbogazoasă", 100, 0.0);
        MixAction stir = new MixAction("Stir", "Amestecare ușoară cu lingura de bar", 10);

        GarnishItem mintSprig = new GarnishItem(
                "Crenguță de mentă proaspătă & felie lime",
                null,
                "Se așază deasupra cuburilor de gheață, lângă pai"
        );

        mojitoBuild.addElement(whiteRum);
        mojitoBuild.addElement(sodaWater);
        mojitoBuild.addElement(stir);
        mojitoBuild.addElement(mintSprig);

        mojito.addStage(mojitoBase);
        mojito.addStage(mojitoBuild);
        cocktailRepository.save(mojito);

        // Negroni
        Cocktail negroni = new Cocktail();
        negroni.setName("Classic Negroni");
        negroni.setDescription("Aperitiv italian clasic, intens și amar-dulce.");
        negroni.setGlassType("Rocks Glass");

        PrepStage negroniStage = new PrepStage("Etapa 1: Mixare pe gheață", 1);
        LiquidIngredient gin = new LiquidIngredient("London Dry Gin", 30, 42.0);
        LiquidIngredient campari = new LiquidIngredient("Campari", 30, 25.0);
        LiquidIngredient sweetVermouth = new LiquidIngredient("Vermut roșu dulce", 30, 16.0);
        MixAction stirIce = new MixAction("Stir", "Amestecare în pahar cu gheață", 25);

        GarnishItem orangePeel = new GarnishItem(
                "Coajă de portocală (Orange Twist)",
                null,
                "Se stoarce ușor peste pahar și se așază pe margine"
        );

        negroniStage.addElement(gin);
        negroniStage.addElement(campari);
        negroniStage.addElement(sweetVermouth);
        negroniStage.addElement(stirIce);
        negroniStage.addElement(orangePeel);

        negroni.addStage(negroniStage);
        cocktailRepository.save(negroni);

        //recenzie de test pentru Mojito
        TastingNote note = new TastingNote();
        note.setAuthor("Alex");
        note.setRating(5);
        note.setComment("Echilibru perfect între lime și mentă!");
        note.setCocktail(mojito);
        tastingNoteRepository.save(note);
    }
}