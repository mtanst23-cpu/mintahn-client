package com.mintahn.client.config;

public class HudElement {
    public String id;
    public String name;
    public boolean enabled;
    public int x;
    public int y;
    public int width;
    public int height;

    public HudElement(String id, String name, boolean enabled, int x, int y, int width, int height) {
        this.id = id;
        this.name = name;
        this.enabled = enabled;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
}
