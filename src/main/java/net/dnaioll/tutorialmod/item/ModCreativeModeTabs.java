package net.dnaioll.tutorialmod.item;

import net.dnaioll.tutorialmod.TutorialMod;
import net.dnaioll.tutorialmod.block.ModBlocks;
import net.minecraft.client.tutorial.Tutorial;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MOD_ID);

    public static final Supplier<CreativeModeTab> ADAMANTIUM_ITEMS_TAB = CREATIVE_MODE_TAB.register("adamantium_items_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.ADAMANTIUM.get()))
                    .title(Component.translatable("creativetab.dnaiolltutorialmod.adamantium_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.ADAMANTIUM);
                        output.accept(ModItems.RAW_ADAMANTIUM);

                        output.accept(ModItems.CHISEL);
                        output.accept(ModItems.FLUTE);
                    }).build());

    public static final Supplier<CreativeModeTab> ADAMANTIUM_BLOCK_TAB = CREATIVE_MODE_TAB.register("adamantium_blocks_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "adamantium_items_tab"))
                    .icon(() -> new ItemStack(ModBlocks.ADAMANTIUM_BLOCK.get()))
                    .title(Component.translatable("creativetab.dnaiolltutorialmod.adamantium_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.ADAMANTIUM_BLOCK);
                        output.accept(ModBlocks.ADAMANTIUM_ORE);
                        output.accept(ModBlocks.DEEPSLATE_ADAMANTIUM_ORE);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
