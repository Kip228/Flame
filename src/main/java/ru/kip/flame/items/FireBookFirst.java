package ru.kip.flame.items;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import ru.kip.flame.abilities.FireChargeFirst;
import ru.kip.flame.ability.Ability;
import ru.kip.flame.components.CraftComponent;
import ru.kip.flame.components.RightClickComponent;
import ru.kip.flame.item.Item;
import ru.kip.flame.recipe.RecipeCreator;
import ru.kip.flame.recipe.RecipeType;

import java.util.List;

public class FireBookFirst extends Item implements
        RightClickComponent,
        CraftComponent {

    public FireBookFirst() {
        MiniMessage mm = MiniMessage.miniMessage();
        super(
                "fire_book_first",
                "fire_book",
                mm.deserialize("<!italic><gold>Fire Book I"),
                List.of(new FireChargeFirst().getName()),
                Material.BOOK,
                false
        );
    }

    @Override
    public Ability getRightAbility() {
        return new FireChargeFirst();
    }

    @Override
    public Recipe createRecipe() {
        return RecipeCreator.createCraftingRecipe(
                this,
                new ItemStack(Material.BOOK),
                new ItemStack(Material.BLAZE_POWDER),
                RecipeType.ROUND
        );
    }
}
