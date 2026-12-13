package dev.rimfore.chipped;

import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.ListEmiIngredient;
import dev.emi.emi.api.widget.WidgetHolder;
import earth.terrarium.chipped.common.recipes.ChippedRecipe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import net.minecraft.class_2561; // Text
import net.minecraft.class_2960; // Identifier

/** Index the Chipped recipes and item tags synchronized by the current server. */
public final class ChippedEmi implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        // Keep no registry or item references across EMI reloads.
        var categories = new LinkedHashMap<class_2960, EmiRecipeCategory>();
        for (var recipe : registry.getRecipeManager().method_8126()) {
            if (!(recipe instanceof ChippedRecipe chipped)) continue;
            var station = EmiStack.of(chipped.icon());
            if (station.isEmpty()) continue;
            var category = categories.computeIfAbsent(station.getId(), id -> {
                var tab = new EmiRecipeCategory(id, station) {
                    @Override public class_2561 getName() { return station.getName(); }
                };
                registry.addCategory(tab);
                registry.addWorkstation(tab, station);
                return tab;
            });

            // A block may belong to more than one group (e.g. bricks).
            // Merge its direct alternatives only. Other blocks in two
            // overlapping tags need not be interchangeable with each other.
            var byOutput = new LinkedHashMap<EmiStack, LinkedHashSet<EmiStack>>();
            for (var tag : chipped.tags()) {
                var items = new LinkedHashSet<EmiStack>();
                for (var entry : tag) {
                    var item = EmiStack.of(entry.comp_349());
                    if (!item.isEmpty()) items.add(item);
                }
                if (items.size() < 2) continue;
                for (var output : items) {
                    byOutput.computeIfAbsent(output, key -> new LinkedHashSet<>()).addAll(items);
                }
            }
            byOutput.forEach((output, candidates) -> {
                candidates.remove(output);
                var choices = new ArrayList<>(candidates);
                // Keep the plain block (e.g. a dark oak door) visible at all times.
                choices.sort((a, b) -> Boolean.compare(!vanilla(a), !vanilla(b)));
                var id = new class_2960("rimfore_chipped", "/" + path(chipped.id()) + "/" + path(output.getId()));
                registry.addRecipe(new Conversion(category, id, alternatives(choices), output));
            });
        }
    }

    private static boolean vanilla(EmiStack item) {
        return item.getId().method_12836().equals("minecraft");
    }

    private static String path(class_2960 id) {
        return id.method_12836() + "/" + id.method_12832();
    }

    private static EmiIngredient alternatives(List<EmiStack> items) {
        return items.size() == 1 ? items.get(0) : new ListEmiIngredient(items, 1);
    }

    private record Conversion(EmiRecipeCategory category, class_2960 id,
                              EmiIngredient input, EmiStack output) implements EmiRecipe {
        @Override public EmiRecipeCategory getCategory() { return category; }
        @Override public class_2960 getId() { return id; }
        @Override public List<EmiIngredient> getInputs() { return List.of(input); }
        @Override public List<EmiStack> getOutputs() { return List.of(output); }
        @Override public int getDisplayWidth() { return 118; }
        @Override public int getDisplayHeight() { return 26; }

        @Override public void addWidgets(WidgetHolder widgets) {
            var choices = input.getEmiStacks();
            if (choices.size() > 1 && vanilla(choices.get(0))) {
                widgets.addSlot(choices.get(0), 0, 4);
                widgets.addText(class_2561.method_43471("rimfore_chipped.or"), 23, 9, 0xff555555, false);
                widgets.addSlot(alternatives(choices.subList(1, choices.size())), 42, 4);
            } else {
                widgets.addSlot(input, 42, 4);
            }
            widgets.addTexture(EmiTexture.EMPTY_ARROW, 64, 5);
            widgets.addSlot(output, 92, 0).large(true).recipeContext(this);
        }
    }
}
