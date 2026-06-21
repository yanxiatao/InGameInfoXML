package df11zomgraves.ingameinfo.network;

import df11zomgraves.ingameinfo.reference.Names;
import df11zomgraves.ingameinfo.util.MathUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record RequestMSPTPacket() implements CustomPacketPayload {
	public static final Type<RequestMSPTPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Names.MODID, "request_mspt"));
	public static final StreamCodec<ByteBuf, RequestMSPTPacket> STREAM_CODEC = StreamCodec.unit(new RequestMSPTPacket());

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void handle(RequestMSPTPacket packet, IPayloadContext context) {
		context.enqueueWork(() -> {
			if (context.flow().isServerbound() && context.player() instanceof ServerPlayer player) {
				MinecraftServer server = player.getServer();
				if (server == null)
					return;
				long[] times = server.getTickTime(player.level().dimension());
				if (times != null) {
					double mspt = MathUtils.mean(times) * 1.0E-6D;
					PacketDistributor.sendToPlayer(player, new ResponseMSPTPacket(mspt));
				}
			}
		});
	}
}
