package com.noolart.noolartpaperplugin.util;

import java.io.File;
import java.io.IOException;

/** Resolves only simple script names inside the configured plugin directory. */
public final class ScriptPath {
    private ScriptPath() {
    }

    public static File resolve(File dataDirectory, String filename) throws IOException {
        if (filename == null || !filename.matches("[A-Za-z0-9_-]+")) {
            throw new IllegalArgumentException("Invalid Python script name");
        }
        File base = dataDirectory.getCanonicalFile();
        File script = new File(base, filename + ".py").getCanonicalFile();
        if (!base.equals(script.getParentFile())) {
            throw new IllegalArgumentException("Python script must remain in the plugin data directory");
        }
        return script;
    }
}
