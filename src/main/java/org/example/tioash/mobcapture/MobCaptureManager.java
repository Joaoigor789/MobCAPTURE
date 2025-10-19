package org.example.tioash.mobcapture;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

import java.util.*;

public class MobCaptureManager {

    // Mobs guardados por jogador (lista para poder guardar vários)
    private static final Map<Player, List<EntityType>> mobsGuardados = new HashMap<>();

    public static void capturarMobsNoRaio(Player player, double raio) {
        Location local = player.getLocation();
        List<EntityType> capturados = mobsGuardados.getOrDefault(player, new ArrayList<>());

        int contador = 0;
        for (Entity e : player.getWorld().getNearbyEntities(local, raio, raio, raio)) {
            if (e instanceof LivingEntity && !(e instanceof Player)) { // Evita capturar players
                capturados.add(e.getType());
                e.remove();
                contador++;
            }
        }

        mobsGuardados.put(player, capturados);

        if (contador > 0) {
            player.sendMessage("§aVocê capturou §e" + contador + " mobs§a!");
        } else {
            player.sendMessage("§cNenhum mob encontrado num raio de " + raio + " blocos.");
        }
    }

    public static boolean liberarMob(Player player) {
        List<EntityType> lista = mobsGuardados.getOrDefault(player, new ArrayList<>());

        if (lista.isEmpty()) {
            player.sendMessage("§cVocê não tem mobs guardados!");
            return false;
        }

        EntityType tipo = lista.remove(0); // Pega o primeiro mob da lista
        player.getWorld().spawnEntity(player.getLocation(), tipo);
        mobsGuardados.put(player, lista);

        player.sendMessage("§aVocê liberou um mob §e" + tipo.name() + "§a!");
        return true;
    }
}
