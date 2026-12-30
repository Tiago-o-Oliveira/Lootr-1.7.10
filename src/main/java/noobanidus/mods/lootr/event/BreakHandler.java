package noobanidus.mods.lootr.event;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.world.BlockEvent;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import noobanidus.mods.lootr.block.BlockLootrBarrel;
import noobanidus.mods.lootr.block.BlockLootrChest;
import noobanidus.mods.lootr.config.BreakingConfig;

public class BreakHandler {

    @SubscribeEvent
    public void onBreak(BlockEvent.BreakEvent event) {
        if (event.world.isRemote
            || !(event.block instanceof BlockLootrChest || event.block instanceof BlockLootrBarrel)) return;
        EntityPlayer player = event.getPlayer();
        if (player == null) return;
        if (player instanceof FakePlayer) {
            if (!BreakingConfig.enableFakePlayerBreak) event.setCanceled(true);
            return;
        }
        ChatStyle aqua = new ChatStyle().setColor(EnumChatFormatting.AQUA);
        if (BreakingConfig.disableBreak) {
            if (player.capabilities.isCreativeMode) {
                if (!player.isSneaking()) {
                    event.setCanceled(true);
                    player.addChatMessage(
                        new ChatComponentTranslation("lootr.message.cannot_break_sneak").setChatStyle(aqua));
                }
            } else {
                event.setCanceled(true);
                player.addChatMessage(new ChatComponentTranslation("lootr.message.cannot_break").setChatStyle(aqua));
            }
        } else if (!player.isSneaking()) {
            event.setCanceled(true);
            player.addChatMessage(new ChatComponentTranslation("lootr.message.should_sneak").setChatStyle(aqua));
            ChatComponentTranslation bold = new ChatComponentTranslation("lootr.message.should_sneak3");
            bold.setChatStyle(
                new ChatStyle().setColor(EnumChatFormatting.AQUA)
                    .setBold(true));
            player.addChatMessage(new ChatComponentTranslation("lootr.message.should_sneak2", bold).setChatStyle(aqua));
        }
    }
}
