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

public class FireBookFourth extends Item implements
        CraftComponent,
        RightClickComponent {

    private final Ability ability;

    public FireBookFourth() {
        this(new FireCharge(
                "IV",
                0.2,
                60,
                0.8,
                4,
                160,
                5000L,
                0.4,
                3,
                0.6F
        ));
    }

    public FireBookFourth(FireCharge ability) {
        MiniMessage mm = MiniMessage.miniMessage();
        super(
                "fire_book_fourth",
                "fire_book",
                mm.deserialize("<!italic><gold>Fire Book IV"),
                List.of(ability.getName()),
                Material.BOOK,
                false
        );

        this.ability = ability;
    }

    @Override
    public Recipe createRecipe() {
        return RecipeCreator.createCraftingRecipe(
                this,
                new FireBookThird().createItemStack(),
                new ItemStack(Material.BLAZE_ROD),
                RecipeType.ROUND
        );
    }

    @Override
    public Ability getRightAbility() {
        return ability;
    }
}
