package df11zomgraves.ingameinfo.network;

import df11zomgraves.ingameinfo.reference.Names;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record RequestSeedPacket() implements CustomPacketPayload {
	public static final Type<RequestSeedPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Names.MODID, "request_seed"));
	public static final StreamCodec<ByteBuf, RequestSeedPacket> STREAM_CODEC = StreamCodec.unit(new RequestSeedPacket());

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void handle(RequestSeedPacket packet, IPayloadContext context) {
		context.enqueueWork(() -> {
			if (context.flow().isServerbound() && context.player() instanceof ServerPlayer player) {
				long seed = player.serverLevel().getSeed();
				PacketDistributor.sendToPlayer(player, new ResponseSeedPacket(seed));
			}
		});
	}
}
