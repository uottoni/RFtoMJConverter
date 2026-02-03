package com.rfmjconverter.blocks;

import com.rfmjconverter.RFMJConverter;
import com.rfmjconverter.tiles.TileEnergyConverter;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockEnergyConverter extends Block implements ITileEntityProvider {
    
    public BlockEnergyConverter() {
        super(Material.IRON);
        setTranslationKey(RFMJConverter.MODID + ".energy_converter");
        setRegistryName("energy_converter");
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.REDSTONE);
        setHardness(3.0f);
        setResistance(15.0f);
        setHarvestLevel("pickaxe", 1);
    }

    @Override
    public TileEntity createNewTileEntity(World worldIn, int meta) {
        return new TileEnergyConverter();
    }

    @Override
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, 
                                  EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (!worldIn.isRemote) {
            TileEntity te = worldIn.getTileEntity(pos);
            if (te instanceof TileEnergyConverter) {
                TileEnergyConverter converter = (TileEnergyConverter) te;
                playerIn.sendMessage(new TextComponentString("§6===== Conversor RF→MJ (DEBUG) ====="));
                playerIn.sendMessage(new TextComponentString(
                    String.format("§aRF: §f%d / %d", 
                        converter.getEnergyStored(), converter.getMaxEnergyStored())
                ));
                playerIn.sendMessage(new TextComponentString("§eTaxa: §f10 RF = 1 MJ"));
                
                // Debug - verificar blocos adjacentes
                playerIn.sendMessage(new TextComponentString("§9Blocos adjacentes:"));
                for (EnumFacing dir : EnumFacing.values()) {
                    TileEntity adjacentTe = worldIn.getTileEntity(pos.offset(dir));
                    if (adjacentTe != null) {
                        String blockName = adjacentTe.getClass().getSimpleName();
                        boolean hasReceiver = adjacentTe.hasCapability(buildcraft.api.mj.MjAPI.CAP_RECEIVER, dir.getOpposite());
                        boolean hasRedstone = adjacentTe.hasCapability(buildcraft.api.mj.MjAPI.CAP_REDSTONE_RECEIVER, dir.getOpposite());
                        String caps = hasReceiver ? "§a✓RCV" : (hasRedstone ? "§e✓RED" : "§c✗");
                        playerIn.sendMessage(new TextComponentString(
                            String.format("  %s: %s [%s]", dir.getName(), blockName, caps)
                        ));
                    }
                }
                
                playerIn.sendMessage(new TextComponentString(
                    String.format("§bMJ Enviado Total: §f%d MJ", converter.getTotalMjSent() / 1000000)
                ));
            }
        }
        return true;
    }

    @SideOnly(Side.CLIENT)
    public void initModel() {
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0, 
            new ModelResourceLocation(getRegistryName(), "inventory"));
    }
}
