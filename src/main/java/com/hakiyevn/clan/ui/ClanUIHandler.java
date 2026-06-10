package com.hakiyevn.clan.ui;

import cn.nukkit.Player;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.player.PlayerFormRespondedEvent;
import cn.nukkit.form.element.ElementButton;
import cn.nukkit.form.window.FormWindowCustom;
import cn.nukkit.form.window.FormWindowModal;
import cn.nukkit.form.window.FormWindowSimple;
import cn.nukkit.plugin.PluginBase;
import com.hakiyevn.clan.manager.ClanManager;
import com.hakiyevn.clan.model.Clan;
import com.hakiyevn.clan.model.ClanMember;

import java.util.*;

public class ClanUIHandler implements Listener {
    
    private PluginBase plugin;
    private ClanManager clanManager;
    private Map<Integer, String> formContext; // Track form context
    
    public ClanUIHandler(PluginBase plugin, ClanManager clanManager) {
        this.plugin = plugin;
        this.clanManager = clanManager;
        this.formContext = new HashMap<>();
    }
    
    // MAIN MENU
    public void openMainMenu(Player player) {
        Clan playerClan = clanManager.findPlayerClan(player.getName());
        
        FormWindowSimple form = new FormWindowSimple("§l§6Clan Menu", "");
        
        if (playerClan == null) {
            form.addButton(new ElementButton("§l§2Create Clan"));
            form.addButton(new ElementButton("§l§3Join Clan"));
        } else {
            form.addButton(new ElementButton("§l§3Clan Info"));
            form.addButton(new ElementButton("§l§5My Clan"));
            form.addButton(new ElementButton("§l§eMembers"));
            form.addButton(new ElementButton("§l§4Clan Chat"));
            
            if (playerClan.getLeaderName().equalsIgnoreCase(player.getName())) {
                form.addButton(new ElementButton("§l§cJoin Requests"));
                form.addButton(new ElementButton("§l§1Settings"));
            }
        }
        
        form.addButton(new ElementButton("§cClose"));
        
        int formId = player.showFormWindow(form);
        formContext.put(formId, "main_menu");
    }
    
    // CREATE CLAN FORM
    private void openCreateClanForm(Player player) {
        FormWindowCustom form = new FormWindowCustom("§l§2Create Clan");
        form.addElement(new cn.nukkit.form.element.ElementInput("Clan Name", "Enter clan name"));
        form.addElement(new cn.nukkit.form.element.ElementInput("Clan Prefix", "Max 4 characters"));
        
        int formId = player.showFormWindow(form);
        formContext.put(formId, "create_clan");
    }
    
    // JOIN CLAN FORM
    private void openJoinClanForm(Player player) {
        FormWindowCustom form = new FormWindowCustom("§l§3Join Clan");
        form.addElement(new cn.nukkit.form.element.ElementInput("Clan Name", "Enter clan name to join"));
        
        int formId = player.showFormWindow(form);
        formContext.put(formId, "join_clan");
    }
    
    // CLAN INFO
    private void openClanInfo(Player player) {
        Clan clan = clanManager.findPlayerClan(player.getName());
        
        if (clan == null) {
            player.sendMessage("§cYou are not in a clan!");
            return;
        }
        
        String info = "§l§6" + clan.getName() + "\n\n" +
                "§7Prefix: §b[" + clan.getPrefix() + "]\n" +
                "§7Leader: §a" + clan.getLeaderName() + "\n" +
                "§7Members: §b" + clan.getMemberCount() + "\n" +
                "§7Created: §a" + new Date(clan.getCreatedTime());
        
        FormWindowModal form = new FormWindowModal("Clan Info", info, "Back", "Close");
        int formId = player.showFormWindow(form);
        formContext.put(formId, "clan_info");
    }
    
    // MY CLAN MENU
    private void openMyClanMenu(Player player) {
        Clan clan = clanManager.findPlayerClan(player.getName());
        
        if (clan == null) {
            player.sendMessage("§cYou are not in a clan!");
            return;
        }
        
        FormWindowSimple form = new FormWindowSimple("§l§5" + clan.getName() + " Menu", 
            "Prefix: [" + clan.getPrefix() + "]");
        
        form.addButton(new ElementButton("View Members"));
        form.addButton(new ElementButton("Leave Clan"));
        form.addButton(new ElementButton("Back"));
        
        int formId = player.showFormWindow(form);
        formContext.put(formId, "my_clan_menu");
    }
    
    // MEMBERS LIST
    private void openMembersList(Player player) {
        Clan clan = clanManager.findPlayerClan(player.getName());
        
        if (clan == null) {
            player.sendMessage("§cYou are not in a clan!");
            return;
        }
        
        FormWindowSimple form = new FormWindowSimple("§l§eMembers (" + clan.getMemberCount() + ")", "");
        
        for (ClanMember member : clan.getMembers()) {
            form.addButton(new ElementButton("§7" + member.getRank() + " - §f" + member.getPlayerName()));
        }
        
        form.addButton(new ElementButton("§cBack"));
        
        int formId = player.showFormWindow(form);
        formContext.put(formId, "members_list");
    }
    
    // JOIN REQUESTS (LEADER ONLY)
    private void openJoinRequests(Player player) {
        Clan clan = clanManager.findPlayerClan(player.getName());
        
        if (clan == null || !clan.getLeaderName().equalsIgnoreCase(player.getName())) {
            player.sendMessage("§cYou are not the clan leader!");
            return;
        }
        
        List<String> requests = clanManager.getJoinRequests(clan.getName());
        
        if (requests.isEmpty()) {
            player.sendMessage("§7No pending join requests!");
            openMainMenu(player);
            return;
        }
        
        FormWindowSimple form = new FormWindowSimple("§l§cJoin Requests", "Total: " + requests.size());
        
        for (String request : requests) {
            form.addButton(new ElementButton("§a✓ Accept - §7" + request));
        }
        
        for (String request : requests) {
            form.addButton(new ElementButton("§c✗ Deny - §7" + request));
        }
        
        form.addButton(new ElementButton("§bBack"));
        
        int formId = player.showFormWindow(form);
        formContext.put(formId, "join_requests|" + clan.getName());
    }
    
    // CLAN SETTINGS (LEADER ONLY)
    private void openClanSettings(Player player) {
        Clan clan = clanManager.findPlayerClan(player.getName());
        
        if (clan == null || !clan.getLeaderName().equalsIgnoreCase(player.getName())) {
            player.sendMessage("§cYou are not the clan leader!");
            return;
        }
        
        FormWindowSimple form = new FormWindowSimple("§l§1Clan Settings", "Leader: " + clan.getLeaderName());
        
        form.addButton(new ElementButton("§cRemove Member"));
        form.addButton(new ElementButton("§1Set Member Rank"));
        form.addButton(new ElementButton("§bBack"));
        
        int formId = player.showFormWindow(form);
        formContext.put(formId, "clan_settings");
    }
    
    // REMOVE MEMBER
    private void openRemoveMember(Player player) {
        Clan clan = clanManager.findPlayerClan(player.getName());
        
        if (clan == null || !clan.getLeaderName().equalsIgnoreCase(player.getName())) {
            player.sendMessage("§cYou are not the clan leader!");
            return;
        }
        
        FormWindowSimple form = new FormWindowSimple("§l§cRemove Member", "");
        
        for (ClanMember member : clan.getMembers()) {
            if (!member.getPlayerName().equalsIgnoreCase(clan.getLeaderName())) {
                form.addButton(new ElementButton("§c✗ " + member.getPlayerName()));
            }
        }
        
        form.addButton(new ElementButton("§bBack"));
        
        int formId = player.showFormWindow(form);
        formContext.put(formId, "remove_member|" + clan.getName());
    }
    
    @EventHandler
    public void onFormRespond(PlayerFormRespondedEvent event) {
        Player player = event.getPlayer();
        int formId = event.getFormID();
        
        if (!formContext.containsKey(formId)) {
            return;
        }
        
        String context = formContext.get(formId);
        formContext.remove(formId);
        
        if (event.getResponse() == null) {
            return;
        }
        
        handleFormResponse(player, context, event.getResponse());
    }
    
    private void handleFormResponse(Player player, String context, Object response) {
        if (context.equals("main_menu")) {
            handleMainMenuResponse(player, (int) response);
        } else if (context.equals("create_clan")) {
            handleCreateClanResponse(player, response);
        } else if (context.equals("join_clan")) {
            handleJoinClanResponse(player, response);
        } else if (context.equals("clan_info")) {
            if ((int) response == 0) {
                openMainMenu(player);
            }
        } else if (context.equals("my_clan_menu")) {
            handleMyClanMenuResponse(player, (int) response);
        } else if (context.equals("members_list")) {
            int buttonId = (int) response;
            if (buttonId == clanManager.findPlayerClan(player.getName()).getMembers().size()) {
                openMainMenu(player);
            }
        } else if (context.startsWith("join_requests")) {
            String[] parts = context.split("\\|");
            String clanName = parts[1];
            handleJoinRequestsResponse(player, (int) response, clanName);
        } else if (context.equals("clan_settings")) {
            handleClanSettingsResponse(player, (int) response);
        } else if (context.startsWith("remove_member")) {
            String[] parts = context.split("\\|");
            String clanName = parts[1];
            handleRemoveMemberResponse(player, (int) response, clanName);
        }
    }
    
    private void handleMainMenuResponse(Player player, int buttonId) {
        Clan playerClan = clanManager.findPlayerClan(player.getName());
        
        if (playerClan == null) {
            if (buttonId == 0) {
                openCreateClanForm(player);
            } else if (buttonId == 1) {
                openJoinClanForm(player);
            }
        } else {
            if (buttonId == 0) {
                openClanInfo(player);
            } else if (buttonId == 1) {
                openMyClanMenu(player);
            } else if (buttonId == 2) {
                openMembersList(player);
            } else if (buttonId == 3) {
                player.sendMessage("§7Type /cc <message> to chat with your clan!");
                openMainMenu(player);
            } else if (playerClan.getLeaderName().equalsIgnoreCase(player.getName())) {
                if (buttonId == 4) {
                    openJoinRequests(player);
                } else if (buttonId == 5) {
                    openClanSettings(player);
                }
            }
        }
    }
    
    private void handleCreateClanResponse(Player player, Object response) {
        if (!(response instanceof List)) return;
        
        List<?> responses = (List<?>) response;
        String clanName = (String) responses.get(0);
        String prefix = (String) responses.get(1);
        
        if (clanName.isEmpty() || prefix.isEmpty()) {
            player.sendMessage("§cPlease fill all fields!");
            openCreateClanForm(player);
            return;
        }
        
        if (prefix.length() > 4) {
            player.sendMessage("§cPrefix must be 4 characters or less!");
            openCreateClanForm(player);
            return;
        }
        
        if (clanManager.createClan(clanName, prefix, player.getName())) {
            player.sendMessage("§a✓ Clan created successfully!");
            player.sendMessage("§6Clan Name: " + clanName);
            player.sendMessage("§6Prefix: [" + prefix + "]");
            openMainMenu(player);
        } else {
            player.sendMessage("§cThat clan name is already taken!");
            openCreateClanForm(player);
        }
    }
    
    private void handleJoinClanResponse(Player player, Object response) {
        if (!(response instanceof List)) return;
        
        List<?> responses = (List<?>) response;
        String clanName = (String) responses.get(0);
        
        if (clanName.isEmpty()) {
            player.sendMessage("§cPlease enter a clan name!");
            openJoinClanForm(player);
            return;
        }
        
        if (clanManager.sendJoinRequest(clanName, player.getName())) {
            player.sendMessage("§a✓ Join request sent to " + clanName + "!");
            openMainMenu(player);
        } else {
            player.sendMessage("§cClan not found or you are already a member!");
            openJoinClanForm(player);
        }
    }
    
    private void handleMyClanMenuResponse(Player player, int buttonId) {
        if (buttonId == 0) {
            openMembersList(player);
        } else if (buttonId == 1) {
            Clan clan = clanManager.findPlayerClan(player.getName());
            if (clan != null) {
                clan.removeMember(player.getName());
                clanManager.save();
                player.sendMessage("§a✓ You left the clan!");
            }
            openMainMenu(player);
        } else {
            openMainMenu(player);
        }
    }
    
    private void handleJoinRequestsResponse(Player player, int buttonId, String clanName) {
        List<String> requests = clanManager.getJoinRequests(clanName);
        
        if (buttonId < requests.size()) {
            String requestedPlayer = requests.get(buttonId);
            clanManager.acceptRequest(clanName, requestedPlayer);
            player.sendMessage("§a✓ Request accepted for " + requestedPlayer);
        } else if (buttonId < requests.size() * 2) {
            String requestedPlayer = requests.get(buttonId - requests.size());
            clanManager.denyRequest(clanName, requestedPlayer);
            player.sendMessage("§c✗ Request denied for " + requestedPlayer);
        }
        
        openJoinRequests(player);
    }
    
    private void handleClanSettingsResponse(Player player, int buttonId) {
        if (buttonId == 0) {
            openRemoveMember(player);
        } else {
            openMainMenu(player);
        }
    }
    
    private void handleRemoveMemberResponse(Player player, int buttonId, String clanName) {
        Clan clan = clanManager.findPlayerClan(player.getName());
        if (clan == null) {
            openMainMenu(player);
            return;
        }
        
        List<ClanMember> members = clan.getMembers();
        if (buttonId < members.size() && !members.get(buttonId).getPlayerName().equalsIgnoreCase(clan.getLeaderName())) {
            String memberName = members.get(buttonId).getPlayerName();
            clanManager.removeMember(clanName, memberName, player.getName());
            player.sendMessage("§a✓ " + memberName + " has been removed from the clan!");
        }
        
        openClanSettings(player);
    }
}