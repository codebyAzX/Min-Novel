package com.example.minpj;

import java.util.HashMap;
import java.util.Map;

public class Room {
    private String baseDescription;
    private String glitchedDescription;
    private Map<String, Room> exits = new HashMap<>();
    private boolean isGlitch;

    public Room(String baseDescription, String glitchedDescription, boolean isGlitch) {
        this.baseDescription = baseDescription;
        this.glitchedDescription = glitchedDescription;
        this.isGlitch = isGlitch;
    }

    public void setExit(String direction, Room neighbor) {
        exits.put(direction, neighbor);
    }

    public String getDescription(int sanity) {
        if (sanity < 50) {
            return "[ИСКАЖЕНО]: " + glitchedDescription;
        }
        return baseDescription;
    }

    public Room getExit(String direction) {
        return exits.get(direction);
    }

    public boolean isGlitch() {
        return isGlitch;
    }
}