package ru.kip.flame.items;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import ru.kip.flame.abilities.FireCharge;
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

    private final Ability ability;

    public FireBookFirst() {
        this(new FireCharge(
                "I",
                0.1,
                40,
                0.4,
                2,
                40,
                5000L,
                0.2,
                1,
                0.2F
        ));
    }

    private FireBookFirst(FireCharge ability) {
        MiniMessage mm = MiniMessage.miniMessage();
        super(
                "fire_book_first",
                "fire_book",
                mm.deserialize("<!italic><gold>Fire Book I"),
                List.of(ability.getName()),
                Material.BOOK,
                false
        );
        this.ability = ability;
    }

    @Override
    public Ability getRightAbility() {
        return ability;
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
