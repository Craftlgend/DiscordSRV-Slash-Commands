package com.craftlgend;

import java.util.Arrays;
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
    FileConfiguration config = this.getConfig();

    public List<String> adminRoles = config.getStringList("admin-roles");// TODO: Remove filertering with Discord Roles
                                                                         // completely

    // #region Command Toggles
    public boolean vanillaCommands = config.getBoolean("vanilla-commands");
    public boolean advancement = config.getBoolean("advancement");
    public boolean attribute = config.getBoolean("attribute");
    public boolean ban = config.getBoolean("ban");
    public boolean banIp = config.getBoolean("ban-ip");
    public boolean banlist = config.getBoolean("banlist");
    public boolean bossbar = config.getBoolean("bossbar");
    public boolean clear = config.getBoolean("clear");
    public boolean clone = config.getBoolean("clone");
    public boolean damage = config.getBoolean("damage");
    public boolean data = config.getBoolean("data");
    public boolean datapack = config.getBoolean("datapack");
    public boolean debug = config.getBoolean("debug");
    public boolean defaultgamemode = config.getBoolean("defaultgamemode");
    public boolean deop = config.getBoolean("deop");
    public boolean difficulty = config.getBoolean("difficulty");
    // #endregion
    // #region Command Overrides
    public List<String> vanillaCommandsOverride = config.getStringList("vanilla-commands-override");
    public List<String> advancementOverride = config.getStringList("advancement-override");
    public List<String> attributeOverride = config.getStringList("attribute-override");
    public List<String> banOverride = config.getStringList("ban-override");
    public List<String> banIpOverride = config.getStringList("ban-ip-override");
    public List<String> banlistOverride = config.getStringList("banlist-override");
    public List<String> bossbarOverride = config.getStringList("bossbar-override");
    public List<String> clearOverride = config.getStringList("clear-override");
    public List<String> cloneOverride = config.getStringList("clone-override");
    public List<String> damageOverride = config.getStringList("damage-override");
    public List<String> dataOverride = config.getStringList("data-override");
    public List<String> datapackOverride = config.getStringList("datapack-override");
    public List<String> debugOverride = config.getStringList("debug-override");
    public List<String> defaultgamemodeOverride = config.getStringList("defaultgamemode-override");
    public List<String> deopOverride = config.getStringList("deop-override");
    public List<String> difficultyOverride = config.getStringList("difficulty-override");
    // #endregion

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info(this.getName() + "has started!");
        getLogger().info("Type of advancement: " + config.get("advancement"));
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
            if (attribute) {//FIXME: Command not clean
                Commands.addAll(new HashSet<>(Arrays.asList(
                        new PluginSlashCommand(this, new CommandData("attribute", "Used to change or read attributes.")
                                .addOptions(new OptionData(OptionType.STRING, "target", "The target player", true),
                                        new OptionData(OptionType.STRING, "attribute",
                                                "The attribute to change or read", true),//TODO: Add autocomplete and selection
                                        new OptionData(OptionType.STRING, "operation",
                                                "The operation to perform", true)
                                                .addChoices(
                                                        new Choice("base", "base"),
                                                        new Choice("get", "get"),
                                                        new Choice("modifier", "modifier")),
                                        new OptionData(OptionType.STRING, "command", "The Command to perform",
                                                true))//TODO: Add autocomplete and selection
                                .setDefaultEnabled(false)))));
            }
        }
        return Commands;
    }

    // #endregion
    // #region Command Implementations
    @SlashCommand(path = "advancement", deferReply = true)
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

        List<String> roles = adminRoles;
        roles.addAll(vanillaCommandsOverride);
        roles.addAll(advancementOverride);
        if (!hasRequiredRole(ctx.getMember(), roles)) {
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

    @SlashCommand(path = "attribute", deferReply = true)
    public void attribute(SlashCommandEvent ctx) {
        String target = Objects.requireNonNull(ctx.getOption("target")).getAsString();
        String attribute = Objects.requireNonNull(ctx.getOption("attribute")).getAsString();
        String operation = Objects.requireNonNull(ctx.getOption("operation")).getAsString();
        String command = Objects.requireNonNull(ctx.getOption("command")).getAsString();

        List<String> roles = adminRoles;
        roles.addAll(vanillaCommandsOverride);
        roles.addAll(attributeOverride);
        if (!hasRequiredRole(ctx.getMember(), roles)) {
            ctx.getHook().sendMessage("You do not have permission to use this command.").setEphemeral(true).queue();
            return;
        }

        if (Bukkit.getPlayer(target) == null) {
            ctx.getHook().sendMessage("The specified player is not online.").setEphemeral(true).queue();
            return;
        }
        Bukkit.getScheduler().runTask(this, () -> Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), String.format("/attribute %1$s %2$s %3$s %4$s", target, attribute, operation, command)));

        ctx.getHook().sendMessageFormat("Attribute given to %1$s", target).setEphemeral(true).queue();
    }
    //#endregion

    private boolean hasRequiredRole(Member member, List<String> neededRoleList) {
        List<Role> roles = member.getRoles();
        return roles.stream().anyMatch(role -> neededRoleList.contains(String.valueOf(role.getIdLong()))
                || neededRoleList.contains(String.valueOf(role.getName())));
    }
}
