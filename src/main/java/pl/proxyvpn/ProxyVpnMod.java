package pl.proxyvpn;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProxyVpnMod implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("proxyvpn");

    @Override
    public void onInitializeClient() {
        ProxyConfig.load();

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(ClientCommandManager.literal("vpn")
                .then(ClientCommandManager.literal("set")
                    .then(ClientCommandManager.argument("dane", StringArgumentType.greedyString())
                        .executes(ctx -> {
                            // format: ip:port [login haslo]
                            String[] parts = StringArgumentType.getString(ctx, "dane").trim().split("\\s+");
                            String[] hp = parts[0].split(":");
                            try {
                                ProxyConfig.host = hp[0];
                                ProxyConfig.port = hp.length > 1 ? Integer.parseInt(hp[1]) : 1080;
                                ProxyConfig.user = parts.length > 1 ? parts[1] : "";
                                ProxyConfig.pass = parts.length > 2 ? parts[2] : "";
                                ProxyConfig.enabled = true;
                                ProxyConfig.save();
                                ctx.getSource().sendFeedback(Text.literal(
                                    "§aVPN wlaczony: " + ProxyConfig.host + ":" + ProxyConfig.port
                                    + " §7(wejdz ponownie na serwer, zeby zadzialalo)"));
                            } catch (NumberFormatException e) {
                                ctx.getSource().sendFeedback(Text.literal(
                                    "§cZly port. Uzycie: /vpn set ip:port [login haslo]"));
                            }
                            return 1;
                        })))
                .then(ClientCommandManager.literal("off").executes(ctx -> {
                    ProxyConfig.enabled = false;
                    ProxyConfig.save();
                    ctx.getSource().sendFeedback(Text.literal("§eVPN wylaczony (obowiazuje od nastepnego polaczenia)"));
                    return 1;
                }))
                .then(ClientCommandManager.literal("status").executes(ctx -> {
                    ctx.getSource().sendFeedback(Text.literal(ProxyConfig.enabled
                        ? "§aVPN ON: " + ProxyConfig.host + ":" + ProxyConfig.port
                        : "§7VPN OFF"));
                    return 1;
                }))
            ));
    }
}
