package noobanidus.mods.lootr.config;

import com.gtnewhorizon.gtnhlib.config.Config;

import noobanidus.mods.lootr.Lootr;

@Config(modid = Lootr.MODID, category = "worldgen")
@Config.LangKey("lootr.config.worldgen")
@Config.Comment({ "How world-generated chests become Lootr chests.",
    "In 1.7.10 world-gen chests are filled immediately, so Lootr watches Forge's ChestGenHooks to learn",
    "which loot category filled each chest, then rolls that category separately for every player." })
public class WorldgenConfig {

    @Config.Comment({
        "Convert chests filled through ChestGenHooks (vanilla dungeons, temples, strongholds, villages and most mods).",
        "Each player gets an independent random roll of the same category." })
    @Config.DefaultBoolean(true)
    public static boolean convertTaggedChests;

    @Config.Comment({
        "Also convert other non-empty chests placed during world generation (mods that fill chests by hand, like",
        "Roguelike Dungeons), including chests a big structure places in neighbouring chunks.",
        "These can't be re-rolled, so every player gets their own copy of the original contents." })
    @Config.DefaultBoolean(true)
    public static boolean convertUntaggedChests;

    @Config.Comment({ "Also convert Et Futurum Requiem's wooden barrels placed during world generation (for example in",
        "our YUNG structure ports). They follow the same rules as chests. Does nothing without Et Futurum." })
    @Config.DefaultBoolean(true)
    public static boolean convertBarrels;

    @Config.Comment("ChestGenHooks categories that should stay as normal chests. Use /lootr categories to list them.")
    @Config.DefaultStringList({ "bonusChest" })
    public static String[] categoryBlacklist;

    @Config.Comment("Dimension IDs where chests are never converted.")
    @Config.DefaultIntList({})
    public static int[] dimensionBlacklist;

    @Config.Comment("If not empty, only these dimension IDs convert chests.")
    @Config.DefaultIntList({})
    public static int[] dimensionWhitelist;

    public static boolean isCategoryBlacklisted(String category) {
        if (category == null || categoryBlacklist == null) return false;
        for (String c : categoryBlacklist) {
            if (c != null && category.equals(c.trim())) return true;
        }
        return false;
    }

    public static boolean isDimensionAllowed(int dim) {
        if (contains(dimensionBlacklist, dim)) return false;
        return dimensionWhitelist == null || dimensionWhitelist.length == 0 || contains(dimensionWhitelist, dim);
    }

    private static boolean contains(int[] list, int value) {
        if (list == null) return false;
        for (int i : list) if (i == value) return true;
        return false;
    }
}
