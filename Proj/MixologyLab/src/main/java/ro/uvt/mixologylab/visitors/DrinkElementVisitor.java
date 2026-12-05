package ro.uvt.mixologylab.visitors;

import ro.uvt.mixologylab.models.GarnishItem;
import ro.uvt.mixologylab.models.LiquidIngredient;
import ro.uvt.mixologylab.models.MixAction;
import ro.uvt.mixologylab.models.PrepStage;

public interface DrinkElementVisitor {
    void visit(LiquidIngredient ingredient);
    void visit(MixAction action);
    void visit(GarnishItem garnish);
    void visit(PrepStage stage);
}