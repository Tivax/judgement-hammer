package com.judgementhammer;

import net.fabricmc.api.ModInitializer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemLore;

import java.util.List;

public class JudgementHammerMod implements ModInitializer {
    public static final String MOD_ID = "judgement_hammer";

    public static final ResourceKey<Item> ITEM_KEY =
            ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "judgement_hammer"));

    public static Item JUDGEMENT_HAMMER;

    /** Copies one component onto the properties (helper so the generic types line up). */
    private static <T> void copy(Item.Properties props, TypedDataComponent<T> c) {
        props.component(c.type(), c.value());
    }

    @Override
    public void onInitialize() {
        Item.Properties props = new Item.Properties().setId(ITEM_KEY);

        // Start from the vanilla mace's exact components (attributes, smash tool data, repair item,
        // enchantability...) so it behaves like a mace, but keep our own name and model.
        for (TypedDataComponent<?> c : Items.MACE.components()) {
            if (c.type() == DataComponents.ITEM_NAME || c.type() == DataComponents.ITEM_MODEL) continue;
            copy(props, c);
        }

        props.rarity(Rarity.EPIC)
             .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
             .component(DataComponents.LORE, new ItemLore(List.of(
                     Component.literal("Mace mechanics: smash attacks, Density, Breach, Wind Burst.").withStyle(ChatFormatting.GRAY),
                     Component.literal("Right-click a player you're looking at to mark them").withStyle(ChatFormatting.GOLD),
                     Component.literal("as JUDGED: they glow through walls and take +30%").withStyle(ChatFormatting.GOLD),
                     Component.literal("extra damage from you for 15s. (25s cooldown)").withStyle(ChatFormatting.GOLD)
             )));

        JUDGEMENT_HAMMER = Registry.register(BuiltInRegistries.ITEM, ITEM_KEY, new JudgementHammerItem(props));
        Judgement.register();
    }
}
