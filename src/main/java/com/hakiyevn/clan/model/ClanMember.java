package com.hakiyevn.clan.model;

public class ClanMember {
    
    private String playerName;
    private String rank;
    private long joinedTime;
    
    public ClanMember(String playerName, String rank) {
        this.playerName = playerName;
        this.rank = rank;
        this.joinedTime = System.currentTimeMillis();
    }
    
    public String getPlayerName() {
        return playerName;
    }
    
    public String getRank() {
        return rank;
    }
    
    public void setRank(String rank) {
        this.rank = rank;
    }
    
    public long getJoinedTime() {
        return joinedTime;
    }
    
    @Override
    public String toString() {
        return playerName + " (" + rank + ")";
    }
}