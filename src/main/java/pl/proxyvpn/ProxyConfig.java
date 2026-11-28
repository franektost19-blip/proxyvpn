package pl.proxyvpn;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class ProxyConfig {
    public static volatile boolean enabled = false;
    public static volatile String host = "";
    public static volatile int port = 1080;
    public static volatile String user = "";
    public static volatile String pass = "";

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("proxyvpn.properties");

    private ProxyConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        try (InputStream in = Files.newInputStream(FILE)) {
            Properties p = new Properties();
            p.load(in);
            enabled = Boolean.parseBoolean(p.getProperty("enabled", "false"));
            host = p.getProperty("host", "");
            port = Integer.parseInt(p.getProperty("port", "1080"));
            user = p.getProperty("user", "");
            pass = p.getProperty("pass", "");
        } catch (IOException | NumberFormatException e) {
            ProxyVpnMod.LOGGER.warn("Nie udalo sie wczytac configu", e);
        }
    }

    public static void save() {
        try (OutputStream out = Files.newOutputStream(FILE)) {
            Properties p = new Properties();
            p.setProperty("enabled", String.valueOf(enabled));
            p.setProperty("host", host);
            p.setProperty("port", String.valueOf(port));
            p.setProperty("user", user);
            p.setProperty("pass", pass);
            p.store(out, "ProxyVPN");
        } catch (IOException e) {
            ProxyVpnMod.LOGGER.warn("Nie udalo sie zapisac configu", e);
        }
    }
}
