package com.rfmjconverter;

import com.rfmjconverter.blocks.ModBlocks;
import com.rfmjconverter.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;

@Mod(modid = RFMJConverter.MODID, name = RFMJConverter.NAME, version = RFMJConverter.VERSION)
public class RFMJConverter {
    public static final String MODID = "rfmjconverter";
    public static final String NAME = "RF to MJ Converter";
    public static final String VERSION = "1.0";

    @Mod.Instance
    public static RFMJConverter instance;

    @SidedProxy(clientSide = "com.rfmjconverter.proxy.ClientProxy", serverSide = "com.rfmjconverter.proxy.ServerProxy")
    public static CommonProxy proxy;

    public static Logger logger;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        ModBlocks.init();
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
}
