package com.hakiyevn.clan.model;

import java.util.*;

public class Clan {
    
    private String name;
    private String prefix;
    private String leaderName;
    private List<ClanMember> members;
    private long createdTime;
    
    public Clan(String name, String prefix, String leaderName) {
        this.name = name;
        this.prefix = prefix;
        this.leaderName = leaderName;
        this.members = new ArrayList<>();
        this.createdTime = System.currentTimeMillis();
        
        members.add(new ClanMember(leaderName, "Leader"));
    }
    
    public String getName() {
        return name;
    }
    
    public String getPrefix() {
        return prefix;
    }
    
    public String getLeaderName() {
        return leaderName;
    }
    
    public List<ClanMember> getMembers() {
        return new ArrayList<>(members);
    }
    
    public int getMemberCount() {
        return members.size();
    }
    
    public long getCreatedTime() {
        return createdTime;
    }
    
    public void addMember(ClanMember member) {
        if (!hasMember(member.getPlayerName())) {
            members.add(member);
        }
    }
    
    public boolean removeMember(String playerName) {
        if (playerName.equalsIgnoreCase(leaderName)) {
            return false;
        }
        
        return members.removeIf(m -> m.getPlayerName().equalsIgnoreCase(playerName));
    }
    
    public boolean hasMember(String playerName) {
        return members.stream()
                .anyMatch(m -> m.getPlayerName().equalsIgnoreCase(playerName));
    }
    
    public boolean setRank(String playerName, String newRank) {
        for (ClanMember member : members) {
            if (member.getPlayerName().equalsIgnoreCase(playerName)) {
                member.setRank(newRank);
                return true;
            }
        }
        return false;
    }
    
    public ClanMember getMember(String playerName) {
        return members.stream()
                .filter(m -> m.getPlayerName().equalsIgnoreCase(playerName))
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public String toString() {
        return "Clan{" +
                "name='" + name + '\'' +
                ", prefix='" + prefix + '\'' +
                ", leader='" + leaderName + '\'' +
                ", members=" + members.size() +
                '}';
    }
}