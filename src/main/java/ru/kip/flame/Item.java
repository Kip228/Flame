package ru.kip.flame;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public abstract class Item {

    private final String id;
    private final String name;
    private final List<String> lore;
    private final Material material;

    protected Item(String id, String name, List<String> lore, Material material) {
        this.id = id;
        this.name = name;
        this.lore = List.copyOf(lore);
        this.material = material;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public List<String> getLore() {
        return this.lore;
    }

    public Material getMaterial() {
        return this.material;
    }

    public ItemStack createItemStack() {
        ItemStack itemStack = new ItemStack(getMaterial());
        ItemMeta meta = itemStack.getItemMeta();

        meta.setDisplayName(getName());
        meta.setLore(getLore());
        meta.getPersistentDataContainer().set(
                Keys.ID,
                PersistentDataType.STRING,
                getId()
        );
        meta.setMaxStackSize(1);

        itemStack.setItemMeta(meta);

        return itemStack;
    }

    public Recipe createRecipe(RecipeType recipeType, ItemStack itemStack, Material material) {

        ShapedRecipe recipe = new ShapedRecipe(
                new NamespacedKey(Flame.getInstance(), getId()),
                createItemStack()
        );

        if (recipeType == RecipeType.ROUND) {

            recipe.shape(
                    "SSS",
                    "SFS",
                    "SSS"
            );

            recipe.setIngredient('F', itemStack);
            recipe.setIngredient('S', material);
        }

        return recipe;
    }

    public Recipe createRecipe(RecipeType recipeType, Material material) {
        return  createRecipe(recipeType, new ItemStack(getMaterial()), material);
    }
}
