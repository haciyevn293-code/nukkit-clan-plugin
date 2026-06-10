package com.hakiyevn.clan;

import cn.nukkit.plugin.PluginBase;
import cn.nukkit.command.CommandExecutor;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandSender;
import cn.nukkit.Player;
import cn.nukkit.event.Listener;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.player.PlayerFormRespondedEvent;
import cn.nukkit.event.inventory.InventoryClickEvent;
import com.hakiyevn.clan.manager.ClanManager;
import com.hakiyevn.clan.commands.ClanCommand;
import com.hakiyevn.clan.commands.ClanChatCommand;
import com.hakiyevn.clan.ui.ClanUIHandler;

public class ClanPlugin extends PluginBase implements Listener, CommandExecutor {
    
    private ClanManager clanManager;
    private ClanUIHandler uiHandler;
    
    @Override
    public void onEnable() {
        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }
        
        this.clanManager = new ClanManager(this);
        this.uiHandler = new ClanUIHandler(this, clanManager);
        
        getServer().getPluginManager().registerEvents(this, this);
        getServer().getPluginManager().registerEvents(uiHandler, this);
        
        getCommand("clan").setExecutor(new ClanCommand(this, clanManager, uiHandler));
        getCommand("cc").setExecutor(new ClanChatCommand(this, clanManager));
        
        getLogger().info("§a[ClanPlugin] Clan System loaded successfully!");
    }
    
    @Override
    public void onDisable() {
        if (clanManager != null) {
            clanManager.save();
        }
        getLogger().info("§c[ClanPlugin] Clan System disabled!");
    }
    
    @EventHandler
    public void onFormResponded(PlayerFormRespondedEvent event) {
        // Handled by ClanUIHandler
    }
    
    public ClanManager getClanManager() {
        return clanManager;
    }
    
    public ClanUIHandler getUIHandler() {
        return uiHandler;
    }
}