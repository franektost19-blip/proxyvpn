package pl.proxyvpn.mixin;

import io.netty.channel.ChannelPipeline;
import io.netty.handler.proxy.Socks5ProxyHandler;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.handler.PacketSizeLogger;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.proxyvpn.ProxyConfig;

import java.net.InetSocketAddress;

@Mixin(ClientConnection.class)
public class ClientConnectionMixin {

    @Inject(method = "addHandlers", at = @At("HEAD"))
    private static void proxyvpn$addProxy(ChannelPipeline pipeline, NetworkSide side, boolean local,
                                          @Nullable PacketSizeLogger logger, CallbackInfo ci) {
        if (local || side != NetworkSide.CLIENTBOUND) return;          // pomijamy singleplayer
        if (!ProxyConfig.enabled || ProxyConfig.host.isEmpty()) return;

        InetSocketAddress proxy = new InetSocketAddress(ProxyConfig.host, ProxyConfig.port);
        Socks5ProxyHandler handler = ProxyConfig.user.isEmpty()
            ? new Socks5ProxyHandler(proxy)
            : new Socks5ProxyHandler(proxy, ProxyConfig.user, ProxyConfig.pass);
        handler.setConnectTimeoutMillis(15000);
        pipeline.addFirst("proxyvpn", handler);
    }
}
