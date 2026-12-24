package ru.kip.flame.recipe;

import org.bukkit.NamespacedKey;
import org.bukkit.inventory.*;
import ru.kip.flame.Flame;
import ru.kip.flame.item.Item;

public class RecipeCreator {
    public static Recipe createCraftingRecipe(
            Item result,
            ItemStack base,
            ItemStack addition,
            RecipeType recipeType
    ) {
        ShapedRecipe recipe = new ShapedRecipe(
                new NamespacedKey(Flame.getInstance(), result.getId()),
                result.createItemStack()
        );
        if (recipeType == RecipeType.ROUND) {
            recipe.shape(
                    "BBB",
                    "BAB",
                    "BBB"
            );

            recipe.setIngredient('A', base);
            recipe.setIngredient('B', addition);
        }

        return recipe;
    }

    public static Recipe createSmithingRecipe(
            Item result,
            ItemStack base,
            ItemStack addition
    ) {
        return new SmithingTransformRecipe(
                new NamespacedKey(Flame.getInstance(), result.getId()),
                result.createItemStack(),
                RecipeChoice.empty(),
                new RecipeChoice.ExactChoice(base),
                new RecipeChoice.ExactChoice(addition)
        );
    }
}
