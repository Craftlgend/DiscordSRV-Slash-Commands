# DiscordSRV-Slash-Commands
This Plugin adds multiple Slash Commands to Discord with a completely customizable config. It adds all vanilla commands and a bunch of additional nice features.

## Content
- [How to use](#how-to-use)
- [Config Setup](#config-setup)
- [All added Commands](#a-list-of-all-added-commands)
- [Development Progress](#development-progress)
- [Release Timeline](#release-timeline)
<br>
<br>
<br>

## How to use

## Config Setup
The Config consists of two sections:


**Commands:**

Here you activate specific commands or command-groups. If a command-group is disabled all commands in that group are disabled.

**Command Overrides:**

In this section you override specific command permissions to fit your individual needs.Depending on the override-type it either adds the role to the command permissions, or replaces the default permissions by the override
Example:

`playerlist-override: [everyone]`

allows everyone to use the playerlist command
<br>
<br>
<br>
## A list of all added Commands:
- /advancement
- /attribute
- /ban
- /ban-ip
- /banlist
- /bossbar
- /clear
- /clone
- /damage
- /data
- /datapack
- /debug
- /defaultgamemode
- /deop
- /difficulty
- /effect
- /enchant
- /execute
- /experience
- /fill
- /fillbiome
- /forceload
- /function
- /gamemode
- /gamerule
- /give
- /help
- /item
- /jfr
- /kick
- /kill
- /list
- /locate
- /loot
- /op
- /pardon
- /pardon-ip
- /particle
- /perf
- /place
- /playsound
- /publish
- /random
- /recipe
- /reload
- /return
- /ride
- /save-all
- /save-off
- /save-on
- /say
- /schedule
- /scoreboard
- /seed
- /setblock
- /setidletimeout
- /setworldspawn
- /spawnpoint
- /spreadplayers
- /stop
- /stopsound
- /summon
- /tag
- /team
- /teleport
- /time
- /tick
- /title
- /tp
- /weather
- /whitelist
- /worldborder
- /xp
<br>
<br>
<br>

## Development Progress
| Command | Discord Command | Functionality | Remarks |
| ------- | ----------------| ------------- | - |
| /advancement | <center><font color="gree">Done|<center><font color="gree">Done|Add advancement autocompletete|
| /attribute |<center><font color="orange">in Progress|<center><font color="gree">Done|Command working but structure not clean|
| /ban |<center><font color="gree">Done|<center><font color="gree">Done||
| /ban-ip |<center>|<center>||
| /banlist |<center>|<center>||
| /bossbar |<center>|<center>||
| /clear |<center>|<center>||
| /clone |<center>|<center>||
| /damage |<center>|<center>||
| /data |<center>|<center>||
| /datapack |<center>|<center>||
| /debug |<center>|<center>||
| /defaultgamemode |<center>|<center>||
| /deop |<center>|<center>||
| /difficulty |<center>|<center>||
| /effect |<center>|<center>||
| /enchant |<center>|<center>||
| /execute |<center>|<center>||
| /experience |<center>|<center>||
| /fill |<center>|<center>||
| /fillbiome |<center>|<center>||
| /forceload |<center>|<center>||
| /function |<center>|<center>||
| /gamemode |<center>|<center>||
| /gamerule |<center>|<center>||
| /give |<center>|<center>||
| /help |<center>|<center>||
| /item |<center>|<center>||
| /jfr |<center>|<center>||
| /kick |<center>|<center>||
| /kill |<center>|<center>||
| /list |<center>|<center>||
| /locate |<center>|<center>||
| /loot |<center>|<center>||
| /op |<center>|<center>||
| /pardon |<center>|<center>||
| /pardon-ip |<center>|<center>||
| /particle |<center>|<center>||
| /perf |<center>|<center>||
| /place |<center>|<center>||
| /playsound |<center>|<center>||
| /publish |<center>|<center>||
| /random |<center>|<center>||
| /recipe |<center>|<center>||
| /reload |<center>|<center>||
| /return |<center>|<center>||
| /ride |<center>|<center>||
| /save-all |<center>|<center>||
| /save-off |<center>|<center>||
| /save-on |<center>|<center>||
| /say |<center>|<center>||
| /schedule |<center>|<center>||
| /scoreboard |<center>|<center>||
| /seed |<center>|<center>||
| /setblock |<center>|<center>||
| /setidletimeout |<center>|<center>||
| /setworldspawn |<center>|<center>||
| /spawnpoint |<center>|<center>||
| /spreadplayers |<center>|<center>||
| /stop |<center>|<center>||
| /stopsound |<center>|<center>||
| /summon |<center>|<center>||
| /tag |<center>|<center>||
| /team |<center>|<center>||
| /teleport |<center>|<center>||
| /time |<center>|<center>||
| /tick |<center>|<center>||
| /title |<center>|<center>||
| /tp |<center>|<center>||
| /weather |<center>|<center>||
| /whitelist |<center>|<center>||
| /worldborder |<center>|<center>||
| /xp |<center>|<center>||


## Release Timeline
| Version | Release Date | Feature Overview |
|-|-|-|
|<center>v1.0.0|<center>1.2.2025|All Vanilla Commands added as Discord Commands; <br> Complete Revamp of the DiscordSRV Console Chat Logic;|