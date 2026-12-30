package noobanidus.mods.lootr.block;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import noobanidus.mods.lootr.Lootr;
import noobanidus.mods.lootr.compat.EtFuturumCompat;
import noobanidus.mods.lootr.config.BreakingConfig;
import noobanidus.mods.lootr.config.MiscConfig;
import noobanidus.mods.lootr.data.LootrStorage;
import noobanidus.mods.lootr.tile.TileLootrBarrel;
import noobanidus.mods.lootr.tile.TileLootrChest;

/**
 * Loot barrel. Looks exactly like Et Futurum's wooden barrel (it borrows that block's icons and renderer, including
 * the 6-way facing in metadata 0-5 and the open lid at +8), but works like a Lootr chest. Only registered when Et
 * Futurum is loaded.
 */
public class BlockLootrBarrel extends BlockContainer {

    public BlockLootrBarrel() {
        super(Material.wood);
        setHardness(2.5F);
        setStepSound(soundTypeWood);
        setHarvestLevel("axe", 0);
        setCreativeTab(Lootr.TAB);
    }

    @Override
    public int getRenderType() {
        Block barrel = EtFuturumCompat.barrel();
        return barrel != null ? barrel.getRenderType() : 0;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        Block barrel = EtFuturumCompat.barrel();
        return barrel != null ? barrel.getIcon(side, meta) : Blocks.planks.getIcon(side, 0);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister reg) {
        // Icons come from Et Futurum's barrel.
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TileLootrBarrel();
    }

    @Override
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase placer, ItemStack stack) {
        world.setBlockMetadataWithNotify(x, y, z, BlockPistonBase.determineOrientation(world, x, y, z, placer), 2);
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hx, float hy,
        float hz) {
        if (world.isRemote) return true;
        TileEntity te = world.getTileEntity(x, y, z);
        if (!(te instanceof TileLootrChest)) return true;
        TileLootrChest barrel = (TileLootrChest) te;
        if (player.isSneaking()) {
            barrel.removeOpener(player.getUniqueID());
            return true;
        }
        player.displayGUIChest(LootrStorage.getInventory(barrel, player));
        barrel.markDirty(); // make sure a freshly generated id is saved with the chunk
        return true;
    }

    @Override
    public Item getItemDropped(int meta, Random rand, int fortune) {
        Block barrel = EtFuturumCompat.barrel();
        return Item.getItemFromBlock(barrel != null ? barrel : Blocks.planks);
    }

    @Override
    public float getExplosionResistance(Entity exploder, World world, int x, int y, int z, double ex, double ey,
        double ez) {
        if (BreakingConfig.blastImmune) return Float.MAX_VALUE;
        if (BreakingConfig.blastResistant) return 16.0F;
        return super.getExplosionResistance(exploder, world, x, y, z, ex, ey, ez);
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World world, int x, int y, int z, int side) {
        return MiscConfig.zeroComparator ? 0 : 1;
    }
}
