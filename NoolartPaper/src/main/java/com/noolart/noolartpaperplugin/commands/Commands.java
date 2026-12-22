package com.noolart.noolartpaperplugin.commands;

import com.noolart.noolartpaperplugin.NoolartPaperPlugin;
import com.noolart.noolartpaperplugin.util.ScriptPath;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.logging.Level;

public class Commands implements CommandExecutor {
    private final NoolartPaperPlugin plugin;

    public Commands(NoolartPaperPlugin plugin) {
        this.plugin = plugin;
    }

    public static void pythonrun(String filename, String argument) {
        runScript(NoolartPaperPlugin.plugin, filename, argument);
    }

    private static void runScript(NoolartPaperPlugin plugin, String filename, String argument) {
        try {
            File script = ScriptPath.resolve(plugin.getDataFolder(), filename);
            if (!script.isFile()) {
                plugin.getLogger().warning("Python script not found: " + filename);
                return;
            }

            Process process = new ProcessBuilder("python", script.getAbsolutePath(),
                    "--id=" + String.valueOf(argument))
                    .redirectErrorStream(true)
                    .start();
            try (BufferedReader output = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = output.readLine()) != null) {
                    plugin.getLogger().info(line);
                }
            }

            if (process.waitFor() != 0) {
                plugin.getLogger().warning("Python script exited unsuccessfully: " + filename);
            }
        } catch (IllegalArgumentException | IOException e) {
            plugin.getLogger().log(Level.WARNING, "Unable to run requested Python script", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            plugin.getLogger().warning("Python script execution interrupted");
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("noolartpaper.admin")) {
            sender.sendMessage("You do not have permission to run scripts.");
            return true;
        }
        if (args.length != 2) {
            return false;
        }
        runScript(plugin, args[0], args[1]);
        return true;
    }
}
