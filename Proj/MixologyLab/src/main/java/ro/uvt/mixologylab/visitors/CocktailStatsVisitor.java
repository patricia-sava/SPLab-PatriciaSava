package ro.uvt.mixologylab.visitors;

import lombok.Getter;
import ro.uvt.mixologylab.models.GarnishItem;
import ro.uvt.mixologylab.models.LiquidIngredient;
import ro.uvt.mixologylab.models.MixAction;
import ro.uvt.mixologylab.models.PrepStage;

@Getter
public class CocktailStatsVisitor implements DrinkElementVisitor {

    private double totalVolumeMl = 0;
    private double totalAlcoholMl = 0;
    private int totalPrepSeconds = 0;
    private int garnishesCount = 0;

    @Override
    public void visit(LiquidIngredient ingredient) {
        totalVolumeMl += ingredient.getVolumeMl();
        totalAlcoholMl += ingredient.getVolumeMl() * (ingredient.getAbvPercentage() / 100.0);
    }

    @Override
    public void visit(MixAction action) {
        totalPrepSeconds += action.getDurationSeconds();
    }

    @Override
    public void visit(GarnishItem garnish) {
        garnishesCount++;
    }

    @Override
    public void visit(PrepStage stage) {
        //metoda accept() din PrepStage va vizita automat toți copiii ei
    }

    public double getAbvPercentage() {
        if (totalVolumeMl == 0) {
            return 0.0;
        }
        double rawAbv = (totalAlcoholMl / totalVolumeMl) * 100.0;
        return Math.round(rawAbv * 10.0) / 10.0;
    }
}