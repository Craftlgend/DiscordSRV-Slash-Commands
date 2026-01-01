package com.craftlgend;

import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import github.scarsz.discordsrv.dependencies.zafarkhaja.semver.Version;

public class ConfigHandler {// TODO: Change config so that it it checks the new config and adjusts the
                            // values, not from the old to the new
    private final static ConfigHandler instance = new ConfigHandler();
    private final static String old_plugin_version_err = "You are trying to run a older Version of DiscordSRV Slash Commands than the config Version. This might lead to issues";
    private final static String unknown_variable_err = "The Variable ''%1$s'' exists in the old config file but not in the new config. Please remove or modify the current config file accordingly.";

    public static void migrate() {
        String configVersionRaw = DiscordsrvSlashCommands.config().getString("ConfigVersion");

        if (configVersionRaw.contains("${version}"))
            configVersionRaw = "0.0.0";

        Version configVersion = Version.valueOf(configVersionRaw.replace("-SNAPSHOT", ""));
        Version pluginVersion = Version
                .valueOf(DiscordsrvSlashCommands.getPlugin().getPluginMeta().getVersion().replace("-SNAPSHOT", ""));

        if (configVersion.equals(pluginVersion))
            return;

        if (configVersion.greaterThan(pluginVersion)) {
            DiscordsrvSlashCommands.warning(
                    old_plugin_version_err);
            return;
        }

        DiscordsrvSlashCommands.info("The DiscordSRV Slash Commands Config was outdated, trying to update...");

        try {
            File oldFile = new File(DiscordsrvSlashCommands.getPlugin().getDataFolder(), "config.yml");
            FileConfiguration oldConfig = YamlConfiguration.loadConfiguration(oldFile);
            File backup = new File(DiscordsrvSlashCommands.getPlugin().getDataFolder(), "config_old.yml");
            oldFile.renameTo(backup);
            DiscordsrvSlashCommands.getPlugin().saveResource("config.yml", false);
            FileConfiguration newConfig = YamlConfiguration
                    .loadConfiguration(new File(DiscordsrvSlashCommands.getPlugin().getDataFolder(), "config.yml"));

            for (String key : oldConfig.getKeys(true)) {
                if (!newConfig.contains(key)) {
                    if (key.equals("value")) {
                        HandleVersionExeptions(key);
                        continue;
                    } else {
                        DiscordsrvSlashCommands.warning(String.format(unknown_variable_err, key));
                        throw new IllegalStateException(
                                String.format(" ''%1$s''' defined in old config but not defined in new config", key));
                    }
                }
                newConfig.set(key, oldConfig.get(key));
            }

            newConfig.set("ConfigVersion", DiscordsrvSlashCommands.getPlugin().getPluginMeta().getVersion());
            newConfig.save(new File(DiscordsrvSlashCommands.getPlugin().getDataFolder(), "config.yml"));
            backup.delete();

        } catch (Exception e) {
            DiscordsrvSlashCommands
                    .warning("Following errror occured while trying to update the config file: " + e);

            File dataFolder = DiscordsrvSlashCommands.getPlugin().getDataFolder();
            File broken = new File(dataFolder, "config.yml");
            File backup = new File(dataFolder, "config_old.yml");

            if (broken.exists()) {
                broken.delete();
            }

            if (backup.exists()) {
                backup.renameTo(broken);
            }

            Bukkit.getScheduler().runTask(DiscordsrvSlashCommands.getPlugin(), () -> Bukkit.getPluginManager().disablePlugin(DiscordsrvSlashCommands.getPlugin()));
        }
    }

    public static ConfigHandler getInstance() {
        return instance;
    }

    private static void HandleVersionExeptions(String key) {
        switch (key) {
            case "value":

                break;

            default:
                return;
        }
    }
}
