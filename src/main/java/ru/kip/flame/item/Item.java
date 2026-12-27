package ru.kip.flame.item;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.DeathProtection;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import ru.kip.flame.util.Keys;

import java.util.List;

public abstract class Item {

    private final String id;
    private final String modelId;
    private final Component name;
    private final List<Component> lore;
    private final Material material;
    private final boolean deathProtection;

    protected Item(String id, String modelId, Component name, List<Component> lore, Material material, boolean deathProtection) {
        this.id = id;
        this.modelId = modelId;
        this.name = name;
        this.lore = List.copyOf(lore);
        this.material = material;
        this.deathProtection = deathProtection;
    }

    public String getId() {
        return this.id;
    }

    public String getModelId() { return this.modelId; }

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
        meta.setItemModel(new NamespacedKey("flame", getModelId()));

        itemStack.setItemMeta(meta);

        if (this.deathProtection) {
            itemStack.setData(DataComponentTypes.DEATH_PROTECTION, DeathProtection.deathProtection().build());
        }

        return itemStack;
    }
}
