// The Runes 0.9.13 recipe keeps its two ingredients package-private.
// Access them in the same package without reflection or a mixin.
package net.runes.crafting;

import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import java.util.List;
import net.minecraft.class_2561; // Text
import net.minecraft.class_2960; // Identifier

/** Show the server's Rune Crafting Altar recipes in EMI. */
public final class RimforeAltarEmi implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        var recipes = registry.getRecipeManager().method_30027(RuneCraftingRecipe.TYPE);
        if (recipes.isEmpty()) return;

        var altar = EmiStack.of(RuneCraftingBlock.ITEM);
        var category = new EmiRecipeCategory(altar.getId(), altar) {
            @Override public class_2561 getName() { return altar.getName(); }
        };
        registry.addCategory(category);
        registry.addWorkstation(category, altar);

        for (var recipe : recipes) {
            var base = EmiIngredient.of(recipe.base);
            var reagent = EmiIngredient.of(recipe.addition);
            var output = EmiStack.of(recipe.result);
            if (base.isEmpty() || reagent.isEmpty() || output.isEmpty()) continue;
            registry.addRecipe(new AltarRecipe(category, recipe.method_8114(), base, reagent, output));
        }
    }

    private record AltarRecipe(EmiRecipeCategory category, class_2960 id, EmiIngredient base,
                               EmiIngredient reagent, EmiStack output) implements EmiRecipe {
        @Override public EmiRecipeCategory getCategory() { return category; }
        @Override public class_2960 getId() { return id; }
        @Override public List<EmiIngredient> getInputs() { return List.of(base, reagent); }
        @Override public List<EmiStack> getOutputs() { return List.of(output); }
        @Override public int getDisplayWidth() { return 116; }
        @Override public int getDisplayHeight() { return 26; }

        @Override public void addWidgets(WidgetHolder widgets) {
            widgets.addSlot(base, 0, 4);
            widgets.addTexture(EmiTexture.PLUS, 22, 6);
            widgets.addSlot(reagent, 39, 4);
            widgets.addTexture(EmiTexture.EMPTY_ARROW, 61, 5);
            widgets.addSlot(output, 90, 0).large(true).recipeContext(this);
        }
    }
}
