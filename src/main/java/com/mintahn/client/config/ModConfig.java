package com.mintahn.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.LinkedHashMap;
import java.util.Map;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "mintahnclient.json");
    public static ModConfig INSTANCE = new ModConfig();

    public boolean toggleSprint = true;
    public boolean fullbright = false;
    public boolean customCrosshair = false;
    public Map<String, HudElement> elements = new LinkedHashMap<>();

    public ModConfig() {
        elements.put("fps", new HudElement("fps", "FPS", true, 8, 8, 65, 18));
        elements.put("cps", new HudElement("cps", "CPS (Chuột)", true, 8, 30, 80, 18));
        elements.put("ping", new HudElement("ping", "Ping (Độ trễ)", true, 8, 52, 75, 18));
        elements.put("coords", new HudElement("coords", "Tọa độ", true, 8, 74, 120, 18));
        elements.put("keystrokes", new HudElement("keystrokes", "Phím bấm", true, 8, 100, 74, 74));
        elements.put("armor", new HudElement("armor", "Độ bền giáp", true, 8, 185, 80, 68));
        elements.put("potions", new HudElement("potions", "Hiệu ứng thuốc", true, 140, 8, 100, 40));
    }

    public static void load() {
        if (FILE.exists()) {
            try (FileReader r = new FileReader(FILE)) {
                ModConfig loaded = GSON.fromJson(r, ModConfig.class);
                if (loaded != null) INSTANCE = loaded;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            save();
        }
    }

    public static void save() {
        try (FileWriter w = new FileWriter(FILE)) {
            GSON.toJson(INSTANCE, w);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
