package me.formercanuck.engine.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import me.formercanuck.collapsedfactory.block.Block;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class FileUtils {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static final File GAME_DIR = new File(System.getProperty("user.home") + File.separator + Constants.WINDOW_TITLE);

    public static void saveBlockToJson(Block block) {
        try {
            File blocksDir = new File(GAME_DIR, "blocks");

            // Create directory if it doesn't exist
            if (!blocksDir.exists()) {
                blocksDir.mkdirs();
            }

            File file = new File(blocksDir, block.getName().toLowerCase() + ".json");

            try (Writer writer = new FileWriter(file)) {
                gson.toJson(block, writer);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void loadAllBlocks() {
        File blocksDir = new File(GAME_DIR, "blocks");

        for (File file : blocksDir.listFiles()) {
            System.out.println(file.getName());
            Block block = getBlockFromJson(file);
        }
    }

    public static Block getBlockFromJson(File blockFile) {
        try {
            try (BufferedReader reader = new BufferedReader(new FileReader(blockFile))) {
                return gson.fromJson(reader, Block.class);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Loads a shader from the game's directory under "shaders"
     * @param shaderName The name of the shader file (e.g., "vertex.glsl")
     * @return Shader source code as a String
     */
    public static String loadShader(String shaderName) {
        File shadersDir = new File(GAME_DIR, "shaders");
        File shaderFile = new File(shadersDir, shaderName + ".glsl");

        if (!shaderFile.exists()) {
            throw new RuntimeException("Shader file not found: " + shaderFile.getAbsolutePath());
        }

        try {
            return readFileAsString(shaderFile);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load shader: " + shaderFile.getAbsolutePath(), e);
        }
    }

    private static String readFileAsString(File file) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(reader)) {

            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n"); // preserve line breaks
            }
            return sb.toString();
        }
    }
}
