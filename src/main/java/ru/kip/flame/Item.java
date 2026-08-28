package ru.kip.flame;

import net.kyori.adventure.text.Component;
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
    private final Component name;
    private final List<Component> lore;
    private final Material material;

    protected Item(String id, Component name, List<Component> lore, Material material) {
        this.id = id;
        this.name = name;
        this.lore = List.copyOf(lore);
        this.material = material;
    }

    public String getId() {
        return this.id;
    }

    public Component getName() {
        return this.name;
    }

    public List<Component> getLore() {
        return this.lore;
    }

    public Material getMaterial() {
        return this.material;
    }

    public ItemStack createItemStack() {
        ItemStack itemStack = new ItemStack(getMaterial());
        ItemMeta meta = itemStack.getItemMeta();

        meta.displayName(getName());
        meta.lore(getLore());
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
                    "BBB",
                    "BAB",
                    "BBB"
            );

            recipe.setIngredient('A', itemStack);
            recipe.setIngredient('B', material);
        }

        return recipe;
    }

    public Recipe createRecipe(RecipeType recipeType, Material material) {
        return  createRecipe(recipeType, new ItemStack(getMaterial()), material);
    }
}
