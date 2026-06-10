package com.hakiyevn.clan.storage;

import cn.nukkit.plugin.PluginBase;
import com.hakiyevn.clan.model.Clan;
import com.hakiyevn.clan.model.ClanMember;

import java.io.*;
import java.util.*;

public class ClanStorage {
    
    private PluginBase plugin;
    private File clansFile;
    
    public ClanStorage(PluginBase plugin) {
        this.plugin = plugin;
        this.clansFile = new File(plugin.getDataFolder(), "clans.txt");
        
        if (!clansFile.exists()) {
            try {
                clansFile.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().error("Failed to create clans file: " + e.getMessage());
            }
        }
    }
    
    public void saveClan(Clan clan) {
        try {
            List<String> allClans = readFile();
            
            allClans.removeIf(line -> line.startsWith(clan.getName() + "|"));
            
            StringBuilder record = new StringBuilder();
            record.append(clan.getName()).append("|");
            record.append(clan.getPrefix()).append("|");
            record.append(clan.getLeaderName()).append("|");
            
            List<ClanMember> members = clan.getMembers();
            for (int i = 0; i < members.size(); i++) {
                ClanMember member = members.get(i);
                record.append(member.getPlayerName()).append(":").append(member.getRank());
                if (i < members.size() - 1) {
                    record.append(",");
                }
            }
            
            allClans.add(record.toString());
            writeFile(allClans);
            
        } catch (Exception e) {
            plugin.getLogger().error("Failed to save clan: " + e.getMessage());
        }
    }
    
    public Map<String, Clan> loadAllClans() {
        Map<String, Clan> clans = new HashMap<>();
        
        try {
            List<String> lines = readFile();
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length < 3) continue;
                
                String name = parts[0];
                String prefix = parts[1];
                String leaderName = parts[2];
                
                Clan clan = new Clan(name, prefix, leaderName);
                
                if (parts.length > 3) {
                    String[] membersStr = parts[3].split(",");
                    for (String memberStr : membersStr) {
                        String[] memberParts = memberStr.split(":");
                        if (memberParts.length == 2) {
                            String playerName = memberParts[0];
                            String rank = memberParts[1];
                            
                            if (!playerName.equalsIgnoreCase(leaderName)) {
                                clan.addMember(new ClanMember(playerName, rank));
                            }
                        }
                    }
                }
                
                clans.put(name.toLowerCase(), clan);
            }
            
        } catch (Exception e) {
            plugin.getLogger().error("Failed to load clans: " + e.getMessage());
        }
        
        return clans;
    }
    
    private List<String> readFile() throws IOException {
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(clansFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        
        return lines;
    }
    
    private void writeFile(List<String> lines) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(clansFile))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
}