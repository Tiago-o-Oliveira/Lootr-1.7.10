package noobanidus.mods.lootr.compat;

import java.lang.reflect.Field;

import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;
import noobanidus.mods.lootr.Lootr;

/**
 * Et Futurum Requiem's barrel, looked up at runtime so EFR stays optional. Only the plain wooden barrel
 * ({@code etfuturum:barrel}) is converted; the metal barrels are player storage upgrades, never world-gen loot.
 */
public final class EtFuturumCompat {

    public static final String MODID = "etfuturum";
    private static final String TILE_CLASS = "ganymedes01.etfuturum.tileentities.TileEntityBarrel";
    private static final String REFERENCE_CLASS = "ganymedes01.etfuturum.lib.Reference";

    private static boolean resolved;
    private static Block barrel;
    private static Class<?> barrelTile;
    private static String soundDomain;

    private EtFuturumCompat() {}

    public static boolean isLoaded() {
        return Loader.isModLoaded(MODID);
    }

    private static void resolve() {
        if (resolved) return;
        resolved = true;
        if (!isLoaded()) return;
        barrel = GameRegistry.findBlock(MODID, "barrel");
        try {
            barrelTile = Class.forName(TILE_CLASS);
        } catch (ClassNotFoundException | LinkageError e) {
            Lootr.LOG.warn("Et Futurum is loaded but its barrel tile entity wasn't found; barrels won't be converted");
        }
        try {
            Field f = Class.forName(REFERENCE_CLASS)
                .getField("MCAssetVer");
            soundDomain = (String) f.get(null);
        } catch (ReflectiveOperationException | LinkageError | RuntimeException e) {
            soundDomain = null; // barrels just stay silent
        }
    }

    /** EFR's wooden barrel block, or null when EFR (or its barrel) isn't there. */
    public static Block barrel() {
        resolve();
        return barrel;
    }

    /** True for an EFR wooden barrel tile that sits in an EFR wooden barrel block. */
    public static boolean isWoodenBarrel(TileEntity te, Block block) {
        resolve();
        return barrel != null && barrelTile != null
            && te != null
            && te.getClass() == barrelTile
            && block == barrel;
    }

    /** True if the tile is an EFR barrel tile of any kind (cheap check used while chunks generate). */
    public static boolean isBarrelTile(TileEntity te) {
        resolve();
        return barrelTile != null && te != null && te.getClass() == barrelTile;
    }

    /** EFR's barrel sound, e.g. "block.barrel.open", or null if it can't be found. */
    public static String sound(String name) {
        resolve();
        return soundDomain == null ? null : soundDomain + ":" + name;
    }
}
