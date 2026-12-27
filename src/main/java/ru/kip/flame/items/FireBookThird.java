package ru.kip.flame.items;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import ru.kip.flame.abilities.FireChargeFirst;
import ru.kip.flame.abilities.FireChargeThird;
import ru.kip.flame.ability.Ability;
import ru.kip.flame.components.CraftComponent;
import ru.kip.flame.components.RightClickComponent;
import ru.kip.flame.item.Item;
import ru.kip.flame.recipe.RecipeCreator;
import ru.kip.flame.recipe.RecipeType;

import java.util.List;

public class FireBookThird extends Item implements
        RightClickComponent,
        CraftComponent {

    public FireBookThird() {
        MiniMessage mm = MiniMessage.miniMessage();
        super(
                "fire_book_third",
                "fire_book",
                mm.deserialize("<!italic><gold>Fire Book III"),
                List.of(new FireChargeThird().getName()),
                Material.BOOK,
                false
        );
    }

    @Override
    public Ability getRightAbility() {
        return new FireChargeThird();
    }

    @Override
    public Recipe createRecipe() {
        return RecipeCreator.createCraftingRecipe(
                this,
                new FireBookSecond().createItemStack(),
                new ItemStack(Material.BLAZE_POWDER),
                RecipeType.ROUND
        );
    }
}
