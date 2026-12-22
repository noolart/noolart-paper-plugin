package com.noolart.noolartpaperplugin.util;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ScriptPathSmokeChecks {
    private ScriptPathSmokeChecks() {
    }

    public static void main(String[] args) throws Exception {
        Path directory = Files.createTempDirectory("noolart-script-check");
        try {
            File script = ScriptPath.resolve(directory.toFile(), "image_paste");
            if (!script.getName().equals("image_paste.py")
                    || !script.getParentFile().equals(directory.toFile().getCanonicalFile())) {
                throw new AssertionError("Expected script path inside data directory");
            }
            for (String invalid : new String[]{null, "", "../escape", "..\\escape", "a/b", "a b", "a.py", "a;whoami"}) {
                try {
                    ScriptPath.resolve(directory.toFile(), invalid);
                    throw new AssertionError("Invalid name accepted: " + invalid);
                } catch (IllegalArgumentException expected) {
                    // Expected: path traversal and compound names are rejected.
                }
            }
        } finally {
            Files.delete(directory);
        }
        System.out.println("Script path smoke checks passed.");
    }
}
