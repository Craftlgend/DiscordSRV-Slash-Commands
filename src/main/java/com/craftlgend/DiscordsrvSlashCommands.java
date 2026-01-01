package com.craftlgend;

import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.advancement.Advancement;
import org.bukkit.advancement.AdvancementProgress;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import github.scarsz.discordsrv.api.commands.PluginSlashCommand;
import github.scarsz.discordsrv.api.commands.SlashCommand;
import github.scarsz.discordsrv.api.commands.SlashCommandProvider;
import github.scarsz.discordsrv.dependencies.jda.api.entities.Member;
import github.scarsz.discordsrv.dependencies.jda.api.entities.Role;
import github.scarsz.discordsrv.dependencies.jda.api.events.interaction.SlashCommandEvent;
import github.scarsz.discordsrv.dependencies.jda.api.interactions.commands.OptionType;
import github.scarsz.discordsrv.dependencies.jda.api.interactions.commands.Command.Choice;
import github.scarsz.discordsrv.dependencies.jda.api.interactions.commands.build.CommandData;
import github.scarsz.discordsrv.dependencies.jda.api.interactions.commands.build.OptionData;

public final class DiscordsrvSlashCommands extends JavaPlugin implements Listener, SlashCommandProvider {
    private FileConfiguration config;

    public List<String> adminRoles;

    // #region Command Toggles
    public boolean vanillaCommands;
    public boolean advancement;
    public boolean attribute;
    public boolean ban;
    public boolean banIp;
    public boolean banlist;
    public boolean bossbar;
    public boolean clear;
    public boolean clone;
    public boolean damage;
    public boolean data;
    public boolean datapack;
    public boolean debug;
    public boolean defaultgamemode;
    public boolean deop;
    public boolean difficulty;
    // #endregion
    // #region Command Overrides
    public String overrideType;

    public List<String> vanillaCommandsOverride;
    public List<String> advancementOverride;
    public List<String> attributeOverride;
    public List<String> banOverride;
    // #endregion

    @Override
    public void onEnable() {
        saveDefaultConfig();
        ConfigHandler.migrate();
        config = config();
        adminRoles = config.getStringList("admin-roles");// TODO: Remove filertering with Discord Roles completely
        vanillaCommands = config.getBoolean("vanilla-commands");
        advancement = config.getBoolean("advancement");
        attribute = config.getBoolean("attribute");
        ban = config.getBoolean("ban");
        banIp = config.getBoolean("ban-ip");
        banlist = config.getBoolean("banlist");
        bossbar = config.getBoolean("bossbar");
        clear = config.getBoolean("clear");
        clone = config.getBoolean("clone");
        damage = config.getBoolean("damage");
        data = config.getBoolean("data");
        datapack = config.getBoolean("datapack");
        debug = config.getBoolean("debug");
        defaultgamemode = config.getBoolean("defaultgamemode");
        deop = config.getBoolean("deop");
        difficulty = config.getBoolean("difficulty");

        overrideType = config.getString("override-type");
        vanillaCommandsOverride = config.getStringList("vanilla-commands-override");
        advancementOverride = config.getStringList("advancement-override");
        attributeOverride = config.getStringList("attribute-override");
        banOverride = config.getStringList("ban-override");

        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
        getLogger().info(this.getName() + " has stopped");
    }

    // #region Slash Commands
    @Override
    public Set<PluginSlashCommand> getSlashCommands() {
        Set<PluginSlashCommand> Commands = new HashSet<>();
        if (vanillaCommands) {
            if (advancement) {
                Commands.addAll(new HashSet<>(Arrays.asList(
                        new PluginSlashCommand(this,
                                new CommandData("advancement", "Manage advancements")
                                        .addOptions(new OptionData(OptionType.STRING, "action", "The action to perform",
                                                true).addChoices(
                                                        new Choice("grant", "grant"),
                                                        new Choice("revoke", "revoke")),
                                                new OptionData(OptionType.STRING, "target",
                                                        "The target player to grant/revoke the advancement to/from",
                                                        true),
                                                new OptionData(OptionType.STRING, "type", "The action to perform",
                                                        true).addChoices(
                                                                new Choice("everything", "everything"),
                                                                new Choice("from", "from"),
                                                                new Choice("only", "only"),
                                                                new Choice("through", "through"),
                                                                new Choice("until", "until")),
                                                new OptionData(OptionType.STRING, "advancement",
                                                        "The advancement to grant/revoke"))// TODO: Add autocomplete and
                                                                                           // selection
                                        .setDefaultEnabled(false)))));
            }
            if (attribute) {// FIXME: Command not clean
                Commands.addAll(new HashSet<>(Arrays.asList(
                        new PluginSlashCommand(this, new CommandData("attribute", "Used to change or read attributes.")
                                .addOptions(new OptionData(OptionType.STRING, "target", "The target player", true),
                                        new OptionData(OptionType.STRING, "attribute",
                                                "The attribute to change or read", true), // TODO: Add autocomplete and
                                                                                          // selection
                                        new OptionData(OptionType.STRING, "operation",
                                                "The operation to perform", true)
                                                .addChoices(
                                                        new Choice("base", "base"),
                                                        new Choice("get", "get"),
                                                        new Choice("modifier", "modifier")),
                                        new OptionData(OptionType.STRING, "command", "The Command to perform",
                                                true))// TODO: Add autocomplete and selection
                                .setDefaultEnabled(false)))));
            }
            if (ban) {
                Commands.addAll(new HashSet<>(
                        Arrays.asList(new PluginSlashCommand(this, new CommandData("ban", "Ban the selected user.")
                                .addOptions(new OptionData(OptionType.STRING, "target", "The target Player", true),
                                        new OptionData(OptionType.STRING, "reason", "The Reason for the ban"))
                                .setDefaultEnabled(false)))));
            }
        }
        return Commands;
    }

    // #endregion
    // #region Command Implementations
    @SlashCommand(path = "advancement", deferReply = true, deferEphemeral = true)
    public void advancement(SlashCommandEvent ctx) {
        String action = Objects.requireNonNull(ctx.getOption("action")).getAsString();
        String target = Objects.requireNonNull(ctx.getOption("target")).getAsString();
        String type = Objects.requireNonNull(ctx.getOption("type")).getAsString();
        String advancementOption = "";

        if (ctx.getOption("advancement") != null) {
            advancementOption = Objects.requireNonNull(ctx.getOption("advancement")).getAsString();
        }

        if (!type.equals("everything") && advancementOption == ""
                || type.equals("everything") && advancementOption != "") {
            ctx.getHook().sendMessage("You must specify an advancement for the selected type.").setEphemeral(true)
                    .queue();
            return;
        }

        if (!hasRequiredRole(ctx.getMember(), vanillaCommandsOverride, advancementOverride)) {
            ctx.getHook().sendMessage("You do not have permission to use this command.").setEphemeral(true).queue();
            return;
        }

        if (Bukkit.getPlayer(target) == null) {
            ctx.getHook().sendMessage("The specified player is not online.").setEphemeral(true).queue();
            return;
        }

        NamespacedKey key = NamespacedKey.fromString(advancementOption);
        if (action.equals("revoke"))
            if (!type.equals("everything")) {
                Bukkit.getScheduler().runTask(this, () -> {
                    AdvancementProgress progress = Bukkit.getPlayer(target)
                            .getAdvancementProgress(Bukkit.getAdvancement(key));
                    for (String criteria : progress.getAwardedCriteria())
                        progress.revokeCriteria(criteria);
                });
                ctx.getHook().sendMessageFormat("advancement %1$s revoked for %2$s", advancement, target)
                        .setEphemeral(true).queue();
            } else {
                Bukkit.getScheduler().runTask(this, () -> {
                    Iterator<Advancement> iterator = Bukkit.getServer().advancementIterator();
                    while (iterator.hasNext()) {
                        Advancement advancement2 = iterator.next();
                        AdvancementProgress progress = Bukkit.getPlayer(target).getAdvancementProgress(advancement2);
                        for (String criteria : progress.getRemainingCriteria()) {
                            progress.revokeCriteria(criteria);
                        }
                    }
                });
                ctx.getHook().sendMessageFormat("All advancements revoked for %1$s", target).setEphemeral(true).queue();
            }
        else {
            if (!type.equals("everything")) {
                Bukkit.getScheduler().runTask(this, () -> {
                    AdvancementProgress progress = Bukkit.getPlayer(target)
                            .getAdvancementProgress(Bukkit.getAdvancement(key));
                    for (String criteria : progress.getRemainingCriteria())
                        progress.awardCriteria(criteria);
                });
                ctx.getHook().sendMessageFormat("advancement %1$s granted to %2$s", advancement, target)
                        .setEphemeral(true).queue();
            } else {
                Bukkit.getScheduler().runTask(this, () -> {
                    Iterator<Advancement> iterator = Bukkit.getServer().advancementIterator();
                    while (iterator.hasNext()) {
                        Advancement advancement2 = iterator.next();
                        AdvancementProgress progress = Bukkit.getPlayer(target).getAdvancementProgress(advancement2);
                        for (String criteria : progress.getRemainingCriteria()) {
                            progress.awardCriteria(criteria);
                        }
                    }
                });
                ctx.getHook().sendMessageFormat("All advancements granted to %1$s", target).setEphemeral(true).queue();
            }
        }
    }

    @SlashCommand(path = "attribute", deferReply = true, deferEphemeral = true)
    public void attribute(SlashCommandEvent ctx) {
        String target = Objects.requireNonNull(ctx.getOption("target")).getAsString();
        String attribute = Objects.requireNonNull(ctx.getOption("attribute")).getAsString();
        String operation = Objects.requireNonNull(ctx.getOption("operation")).getAsString();
        String command = Objects.requireNonNull(ctx.getOption("command")).getAsString();

        if (!hasRequiredRole(ctx.getMember(), vanillaCommandsOverride, attributeOverride)) {
            ctx.getHook().sendMessage("You do not have permission to use this command.").setEphemeral(true).queue();
            return;
        }

        if (Bukkit.getPlayer(target) == null) {
            ctx.getHook().sendMessage("The specified player is not online.").setEphemeral(true).queue();
            return;
        }
        Bukkit.getScheduler().runTask(this, () -> Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(),
                String.format("/attribute %1$s %2$s %3$s %4$s", target, attribute, operation, command)));

        ctx.getHook().sendMessageFormat("Attribute given to %1$s", target).setEphemeral(true).queue();
    }

    @SlashCommand(path = "ban", deferReply = true, deferEphemeral = true)
    public void ban(SlashCommandEvent ctx) {
        String target = Objects.requireNonNull(ctx.getOption("target")).getAsString();
        String reason;
        if (ctx.getOption("reason") != null)
            reason = Objects.requireNonNull(ctx.getOption("reason")).getAsString();
        else
            reason = null;

        if (!hasRequiredRole(ctx.getMember(), vanillaCommandsOverride, banOverride)) {
            ctx.getHook().sendMessage("You do not have permission to use this command.").setEphemeral(true).queue();
            return;
        }

        Bukkit.getScheduler().runTask(this,
                () -> Bukkit.getOfflinePlayer(target).ban(reason, new Date(System.currentTimeMillis()), ""));
        ctx.getHook().sendMessageFormat("Banned %1$s", target).setEphemeral(true).queue();
    }
    // #endregion

    private boolean hasRequiredRole(Member member, List<String> overrideSectionRoles, List<String> overrideRoles) {
        List<String> adminRoles2 = adminRoles;
        switch (overrideType) {
            case "replace":
                if (!overrideSectionRoles.isEmpty()) {
                    adminRoles2.clear();
                    adminRoles2.addAll(overrideSectionRoles);
                }
                if (!overrideRoles.isEmpty()) {
                    adminRoles2.clear();
                    adminRoles2.addAll(overrideRoles);
                }
                break;
            case "add":
                adminRoles2.addAll(overrideSectionRoles);
                adminRoles2.addAll(overrideRoles);
                break;
            default:
                getLogger().severe("Override-type not defined in config.yml");
                break;
        }
        List<Role> roles = member.getRoles();
        return roles.stream().anyMatch(role -> adminRoles2.contains(String.valueOf(role.getIdLong()))
                || adminRoles2.contains(role.getName()));
    }

    public static DiscordsrvSlashCommands getPlugin() {
        return getPlugin(DiscordsrvSlashCommands.class);
    }

    public static FileConfiguration config() {
        return getPlugin().getConfig();
    }

    public static void info(String info) {
        getPlugin().getLogger().info(info);
    }

    public static void warning(String warning) {
        getPlugin().getLogger().warning(warning);
    }
}
