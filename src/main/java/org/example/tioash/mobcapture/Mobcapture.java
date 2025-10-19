package org.example.tioash.mobcapture;

import org.bukkit.plugin.java.JavaPlugin;

public class Mobcapture extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("[MobCapture] Plugin iniciado com sucesso!");

        // Registro do comando
        getCommand("capturarmob").setExecutor(new CapturarMobCommand());
    }

    @Override
    public void onDisable() {
        getLogger().info("[MobCapture] Plugin desativado!");
    }
}
