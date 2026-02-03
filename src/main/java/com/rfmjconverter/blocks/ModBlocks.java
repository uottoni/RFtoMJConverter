package com.rfmjconverter.blocks;

import com.rfmjconverter.tiles.TileEnergyConverter;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod.EventBusSubscriber
public class ModBlocks {
    
    public static BlockEnergyConverter energyConverter;

    public static void init() {
        energyConverter = new BlockEnergyConverter();
        GameRegistry.registerTileEntity(TileEnergyConverter.class, "energy_converter");
    }

    @SideOnly(Side.CLIENT)
    public static void initModels() {
        energyConverter.initModel();
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll(energyConverter);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
            new ItemBlock(energyConverter).setRegistryName(energyConverter.getRegistryName())
        );
    }
}
