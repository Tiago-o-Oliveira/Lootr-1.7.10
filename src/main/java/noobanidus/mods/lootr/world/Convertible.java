package noobanidus.mods.lootr.world;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.world.World;

import noobanidus.mods.lootr.Lootr;
import noobanidus.mods.lootr.compat.EtFuturumCompat;
import noobanidus.mods.lootr.config.WorldgenConfig;

/** Which world-gen containers Lootr replaces, and with what. */
final class Convertible {

    private Convertible() {}

    /** True for a tile that might become convertible once its block is known (cheap, used during generation). */
    static boolean isCandidateTile(TileEntity te) {
        if (te == null) return false;
        if (te.getClass() == TileEntityChest.class) return true;
        return WorldgenConfig.convertBarrels && Lootr.BARREL != null && EtFuturumCompat.isBarrelTile(te);
    }

    /** The Lootr block that should replace this container, or null if it stays as it is. */
    static Block replacement(World world, TileEntity te) {
        if (te == null || te.isInvalid() || !(te instanceof IInventory)) return null;
        Block block = world.getBlock(te.xCoord, te.yCoord, te.zCoord);
        if (te.getClass() == TileEntityChest.class) {
            // modded chest subclasses (iron chests etc.) stay as they are
            if (block == Blocks.chest) return Lootr.CHEST;
            if (block == Blocks.trapped_chest) return Lootr.TRAPPED_CHEST;
            return null;
        }
        if (WorldgenConfig.convertBarrels && Lootr.BARREL != null && EtFuturumCompat.isWoodenBarrel(te, block)) {
            return Lootr.BARREL;
        }
        return null;
    }

    /** Metadata for the replacement block: chests face N/S/W/E (2-5), barrels keep their 6-way facing (lid closed). */
    static int replacementMeta(Block replacement, int oldMeta) {
        if (replacement == Lootr.BARREL) return oldMeta & 7;
        return oldMeta < 2 || oldMeta > 5 ? 3 : oldMeta;
    }
}
