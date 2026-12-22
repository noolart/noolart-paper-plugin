# Changelog

## Repository maintenance

- Added accurate project documentation, build instructions and runtime-data requirements.
- Updated the Maven repository URL to the current official Paper endpoint, modernized build plugins, and removed the redundant directly bundled Spigot API dependency.
- Removed stale registrations for the absent `Video` and `Text` classes.
- Restricted server-management, file operations, generated worlds, script invocation and balance grants to an operator-default permission.
- Validated Python script filenames within the plugin data directory and passed arguments without shell-style command concatenation. Script output goes to the server log rather than public chat.
- Moved periodic Bukkit world/player access to the primary server thread and removed debug exposure of the plugin data path.
- Added an independent regression check for safe script paths and improved development ignore rules.

The original external assets are unavailable, and live server testing remains outstanding.
