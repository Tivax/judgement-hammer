package com.judgementhammer;

import net.fabricmc.api.ModInitializer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemLore;

import java.util.List;

public class JudgementHammerMod implements ModInitializer {
    public static final String MOD_ID = "judgement_hammer";

    public static final ResourceKey<Item> ITEM_KEY =
            ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "judgement_hammer"));

    public static Item JUDGEMENT_HAMMER;

    @Override
    public void onInitialize() {
        // Same stats the vanilla mace is built with (set directly, because the vanilla
        // item's components aren't available yet while mods are initializing).
        Item.Properties props = new Item.Properties()
                .setId(ITEM_KEY)
                .rarity(Rarity.EPIC)
                .durability(500)
                .component(DataComponents.TOOL, MaceItem.createToolProperties())
                .attributes(MaceItem.createAttributes())
                .repairable(Items.BREEZE_ROD)
                .enchantable(15)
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
