package net.dirt.vechnayamerzlota.item;

import net.dirt.vechnayamerzlota.VechnayaMerzlota;
import net.dirt.vechnayamerzlota.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, VechnayaMerzlota.MOD_ID);

    public static final RegistryObject<CreativeModeTab> VECHNAYA_MERZLOTA_TAB = CREATIVE_MODE_TABS.register("vechnaya_merzlota_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.DOUBLOON.get()))
                    .title(Component.translatable("creativetab.vechnaya_merzlota_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.DOUBLOON.get());

                        pOutput.accept(ModBlocks.PERMAFROST_BLOCK.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
