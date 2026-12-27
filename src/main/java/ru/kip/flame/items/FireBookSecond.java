package ru.kip.flame.items;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import ru.kip.flame.abilities.FireChargeFirst;
import ru.kip.flame.abilities.FireChargeSecond;
import ru.kip.flame.ability.Ability;
import ru.kip.flame.components.CraftComponent;
import ru.kip.flame.components.RightClickComponent;
import ru.kip.flame.item.Item;
import ru.kip.flame.recipe.RecipeCreator;
import ru.kip.flame.recipe.RecipeType;

import java.util.List;

public class FireBookSecond extends Item implements
        RightClickComponent,
        CraftComponent {

    public FireBookSecond() {
        MiniMessage mm = MiniMessage.miniMessage();
        super(
                "fire_book_second",
                "fire_book",
                mm.deserialize("<!italic><gold>Fire Book II"),
                List.of(new FireChargeSecond().getName()),
                Material.BOOK,
                false
        );
    }

    @Override
    public Ability getRightAbility() {
        return new FireChargeSecond();
    }

    @Override
    public Recipe createRecipe() {
        return RecipeCreator.createCraftingRecipe(
                this,
                new FireBookFirst().createItemStack(),
                new ItemStack(Material.BLAZE_POWDER),
                RecipeType.ROUND
        );
    }
}
