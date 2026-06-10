package com.hakiyevn.clan.commands;

import cn.nukkit.command.Command;
import cn.nukkit.command.CommandExecutor;
import cn.nukkit.command.CommandSender;
import cn.nukkit.Player;
import cn.nukkit.Server;
import cn.nukkit.plugin.PluginBase;
import com.hakiyevn.clan.manager.ClanManager;
import com.hakiyevn.clan.model.Clan;
import com.hakiyevn.clan.model.ClanMember;

public class ClanChatCommand implements CommandExecutor {
    
    private PluginBase plugin;
    private ClanManager clanManager;
    
    public ClanChatCommand(PluginBase plugin, ClanManager clanManager) {
        this.plugin = plugin;
        this.clanManager = clanManager;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cThis command can only be used by players!");
            return true;
        }
        
        Player player = (Player) sender;
        
        if (args.length == 0) {
            player.sendMessage("§cUsage: /cc <message>");
            return true;
        }
        
        Clan clan = clanManager.findPlayerClan(player.getName());
        
        if (clan == null) {
            player.sendMessage("§cYou are not in a clan!");
            return true;
        }
        
        StringBuilder messageBuilder = new StringBuilder();
        for (String word : args) {
            messageBuilder.append(word).append(" ");
        }
        String message = messageBuilder.toString().trim();
        
        ClanMember member = clan.getMember(player.getName());
        String rank = member != null ? member.getRank() : "Member";
        
        String clanMessage = String.format("§b[%s] §6%s §f%s§7: §a%s", 
            clan.getPrefix(), rank, player.getName(), message);
        
        for (ClanMember m : clan.getMembers()) {
            Player p = Server.getInstance().getPlayer(m.getPlayerName());
            if (p != null && p.isOnline()) {
                p.sendMessage(clanMessage);
            }
        }
        
        return true;
    }
}