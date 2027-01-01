package net.dnaioll.tutorialmod.item;

import net.dnaioll.tutorialmod.TutorialMod;
import net.dnaioll.tutorialmod.item.custom.ChiselItem;
import net.dnaioll.tutorialmod.item.custom.FluteItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(TutorialMod.MOD_ID);

    public static final DeferredItem<Item> ADAMANTIUM = ITEMS.register("adamantium",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_ADAMANTIUM = ITEMS.register("raw_adamantium",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CHISEL = ITEMS.register("chisel",
            () -> new ChiselItem(new Item.Properties().durability(48)));

    public static final DeferredItem<Item> FLUTE = ITEMS.register("flute",
            () -> new FluteItem(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
