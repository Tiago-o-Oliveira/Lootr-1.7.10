package noobanidus.mods.lootr;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.common.MinecraftForge;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import noobanidus.mods.lootr.block.BlockLootrBarrel;
import noobanidus.mods.lootr.block.BlockLootrChest;
import noobanidus.mods.lootr.command.CommandLootr;
import noobanidus.mods.lootr.compat.EtFuturumCompat;
import noobanidus.mods.lootr.event.BreakHandler;
import noobanidus.mods.lootr.tile.TileLootrBarrel;
import noobanidus.mods.lootr.tile.TileLootrChest;
import noobanidus.mods.lootr.world.WorldGenHandler;

@Mod(
    modid = Lootr.MODID,
    name = "Lootr",
    version = Tags.VERSION,
    acceptedMinecraftVersions = "[1.7.10]",
    dependencies = "required-after:gtnhlib@[0.11.23,);after:etfuturum;")
public class Lootr {

    public static final String MODID = "lootr";
    public static final Logger LOG = LogManager.getLogger("Lootr");

    @Mod.Instance(MODID)
    public static Lootr instance;

    @SidedProxy(
        clientSide = "noobanidus.mods.lootr.client.ClientProxy",
        serverSide = "noobanidus.mods.lootr.CommonProxy")
    public static CommonProxy proxy;

    public static Block CHEST;
    public static Block TRAPPED_CHEST;
    /** Null unless Et Futurum Requiem is loaded. */
    public static Block BARREL;

    public static final CreativeTabs TAB = new CreativeTabs(MODID) {

        @Override
        public Item getTabIconItem() {
            return Item.getItemFromBlock(CHEST);
        }
    };

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        CHEST = new BlockLootrChest(false).setBlockName("lootr_chest");
        TRAPPED_CHEST = new BlockLootrChest(true).setBlockName("lootr_trapped_chest");
        GameRegistry.registerBlock(CHEST, "lootr_chest");
        GameRegistry.registerBlock(TRAPPED_CHEST, "lootr_trapped_chest");
        GameRegistry.registerTileEntity(TileLootrChest.class, "lootr:lootr_chest");
        if (EtFuturumCompat.isLoaded()) {
            BARREL = new BlockLootrBarrel().setBlockName("lootr_barrel");
            GameRegistry.registerBlock(BARREL, "lootr_barrel");
            GameRegistry.registerTileEntity(TileLootrBarrel.class, "lootr:lootr_barrel");
        }

        proxy.preInit();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        WorldGenHandler handler = new WorldGenHandler();
        MinecraftForge.EVENT_BUS.register(handler);
        FMLCommonHandler.instance()
            .bus()
            .register(handler);
        MinecraftForge.EVENT_BUS.register(new BreakHandler());
        proxy.init();
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit();
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandLootr());
    }
}
