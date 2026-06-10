package com.hakiyevn.clan.manager;

import cn.nukkit.plugin.PluginBase;
import com.hakiyevn.clan.model.Clan;
import com.hakiyevn.clan.model.ClanMember;
import com.hakiyevn.clan.storage.ClanStorage;

import java.util.*;

public class ClanManager {
    
    private PluginBase plugin;
    private ClanStorage storage;
    private Map<String, Clan> clans;
    private Map<String, Queue<String>> joinRequests;
    
    public ClanManager(PluginBase plugin) {
        this.plugin = plugin;
        this.storage = new ClanStorage(plugin);
        this.clans = new HashMap<>();
        this.joinRequests = new HashMap<>();
        loadFromStorage();
    }
    
    // CREATE CLAN
    public boolean createClan(String clanName, String prefix, String leaderName) {
        if (clans.containsKey(clanName.toLowerCase())) {
            return false;
        }
        
        Clan newClan = new Clan(clanName, prefix, leaderName);
        clans.put(clanName.toLowerCase(), newClan);
        joinRequests.put(clanName.toLowerCase(), new LinkedList<>());
        storage.saveClan(newClan);
        return true;
    }
    
    // SEND JOIN REQUEST
    public boolean sendJoinRequest(String clanName, String playerName) {
        String clanKey = clanName.toLowerCase();
        
        if (!clans.containsKey(clanKey)) {
            return false;
        }
        
        Clan clan = clans.get(clanKey);
        
        if (clan.hasMember(playerName)) {
            return false;
        }
        
        Queue<String> requests = joinRequests.get(clanKey);
        if (!requests.contains(playerName)) {
            requests.add(playerName);
        }
        return true;
    }
    
    // ACCEPT JOIN REQUEST
    public boolean acceptRequest(String clanName, String playerName) {
        String clanKey = clanName.toLowerCase();
        
        if (!clans.containsKey(clanKey)) {
            return false;
        }
        
        Clan clan = clans.get(clanKey);
        Queue<String> requests = joinRequests.get(clanKey);
        
        if (requests.remove(playerName)) {
            ClanMember member = new ClanMember(playerName, "Member");
            clan.addMember(member);
            storage.saveClan(clan);
            return true;
        }
        return false;
    }
    
    // DENY JOIN REQUEST
    public boolean denyRequest(String clanName, String playerName) {
        String clanKey = clanName.toLowerCase();
        Queue<String> requests = joinRequests.get(clanKey);
        return requests != null && requests.remove(playerName);
    }
    
    // REMOVE MEMBER
    public boolean removeMember(String clanName, String playerName, String leaderName) {
        String clanKey = clanName.toLowerCase();
        
        if (!clans.containsKey(clanKey)) {
            return false;
        }
        
        Clan clan = clans.get(clanKey);
        
        if (!clan.getLeaderName().equalsIgnoreCase(leaderName)) {
            return false;
        }
        
        if (clan.removeMember(playerName)) {
            storage.saveClan(clan);
            return true;
        }
        return false;
    }
    
    // FIND CLAN
    public Clan findClan(String clanName) {
        return clans.get(clanName.toLowerCase());
    }
    
    // FIND PLAYER'S CLAN
    public Clan findPlayerClan(String playerName) {
        for (Clan clan : clans.values()) {
            if (clan.hasMember(playerName)) {
                return clan;
            }
        }
        return null;
    }
    
    // GET JOIN REQUESTS
    public List<String> getJoinRequests(String clanName) {
        String clanKey = clanName.toLowerCase();
        Queue<String> requests = joinRequests.get(clanKey);
        return requests != null ? new ArrayList<>(requests) : new ArrayList<>();
    }
    
    // GET ALL CLANS
    public Collection<Clan> getAllClans() {
        return clans.values();
    }
    
    private void loadFromStorage() {
        clans.putAll(storage.loadAllClans());
    }
    
    public void save() {
        for (Clan clan : clans.values()) {
            storage.saveClan(clan);
        }
    }
}