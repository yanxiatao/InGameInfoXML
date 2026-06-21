package df11zomgraves.ingameinfo.network;

import df11zomgraves.ingameinfo.reference.Names;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = Names.MODID, bus = EventBusSubscriber.Bus.MOD)
public class PacketHandler {

	public PacketHandler() {
	}

	public static void init() {
		// Registration happens via the event system now
	}

	@SubscribeEvent
	public static void register(final RegisterPayloadHandlersEvent event) {
		final PayloadRegistrar registrar = event.registrar("1");

		// Register server-bound packets (client -> server)
		registrar.playToServer(
			RequestSeedPacket.TYPE,
			RequestSeedPacket.STREAM_CODEC,
			RequestSeedPacket::handle
		);

		registrar.playToServer(
			RequestMSPTPacket.TYPE,
			RequestMSPTPacket.STREAM_CODEC,
			RequestMSPTPacket::handle
		);

		// Register client-bound packets (server -> client)
		registrar.playToClient(
			ResponseSeedPacket.TYPE,
			ResponseSeedPacket.STREAM_CODEC,
			ResponseSeedPacket::handle
		);

		registrar.playToClient(
			ResponseMSPTPacket.TYPE,
			ResponseMSPTPacket.STREAM_CODEC,
			ResponseMSPTPacket::handle
		);
	}
}
