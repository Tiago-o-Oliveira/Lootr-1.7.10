package noobanidus.mods.lootr.tile;

import noobanidus.mods.lootr.compat.EtFuturumCompat;

/**
 * A Lootr barrel. Same per-player storage as the chest; it opens its lid (metadata bit 8, like Et Futurum's barrel)
 * and plays the barrel sounds while someone is using it.
 */
public class TileLootrBarrel extends TileLootrChest {

    @Override
    public void updateEntity() {
        if (worldObj == null || worldObj.isRemote) return;
        ++ticksSinceSync;
        if (numPlayersUsing != 0 && (ticksSinceSync + xCoord + yCoord + zCoord) % 200 == 0) {
            numPlayersUsing = countPlayersUsing();
        }
        int meta = worldObj.getBlockMetadata(xCoord, yCoord, zCoord);
        boolean open = meta > 7;
        if (numPlayersUsing > 0 && !open) {
            worldObj.setBlockMetadataWithNotify(xCoord, yCoord, zCoord, (meta & 7) | 8, 2);
            playSound("block.barrel.open");
        } else if (numPlayersUsing <= 0 && open) {
            worldObj.setBlockMetadataWithNotify(xCoord, yCoord, zCoord, meta & 7, 2);
            playSound("block.barrel.close");
        }
    }

    private void playSound(String name) {
        String sound = EtFuturumCompat.sound(name);
        if (sound == null) return;
        worldObj.playSoundEffect(
            xCoord + 0.5D,
            yCoord + 0.5D,
            zCoord + 0.5D,
            sound,
            0.5F,
            worldObj.rand.nextFloat() * 0.1F + 0.9F);
    }
}
