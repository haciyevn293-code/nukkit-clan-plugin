package com.hakiyevn.clan.commands;

import cn.nukkit.command.Command;
import cn.nukkit.command.CommandExecutor;
import cn.nukkit.command.CommandSender;
import cn.nukkit.Player;
import cn.nukkit.plugin.PluginBase;
import com.hakiyevn.clan.manager.ClanManager;
import com.hakiyevn.clan.ui.ClanUIHandler;

public class ClanCommand implements CommandExecutor {
    
    private PluginBase plugin;
    private ClanManager clanManager;
    private ClanUIHandler uiHandler;
    
    public ClanCommand(PluginBase plugin, ClanManager clanManager, ClanUIHandler uiHandler) {
        this.plugin = plugin;
        this.clanManager = clanManager;
        this.uiHandler = uiHandler;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cThis command can only be used by players!");
            return true;
        }
        
        Player player = (Player) sender;
        
        // Open main clan menu
        uiHandler.openMainMenu(player);
        
        return true;
    }
}