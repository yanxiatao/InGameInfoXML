package df11zomgraves.ingameinfo;

import java.nio.file.Path;
import java.nio.file.Paths;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import df11zomgraves.ingameinfo.command.arguments.InGameInfoArgumentTypes;
import df11zomgraves.ingameinfo.handler.ConfigurationHandler;
import df11zomgraves.ingameinfo.handler.Ticker;
import df11zomgraves.ingameinfo.network.PacketHandler;
import df11zomgraves.ingameinfo.reference.Names;
import df11zomgraves.ingameinfo.tag.TagRegistry;
import df11zomgraves.ingameinfo.value.ValueRegistry;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.fml.loading.FMLPaths;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Names.MODID)
public class InGameInfoXML {
	public static Logger logger = LogManager.getLogger(Names.MODID);
	public static long seed = 0;
	public static double mspt = -1;
	public static double tps = -1;
	public static boolean serverInstalled = false;
	public static boolean existMSPT = false;

	public InGameInfoXML(IEventBus modEventBus, ModContainer modContainer) {
		PacketHandler.init();
		modContainer.registerConfig(ModConfig.Type.CLIENT, ConfigurationHandler.SPEC);
		modEventBus.addListener(this::clientSetup);
		InGameInfoArgumentTypes.COMMAND_ARGUMENT_TYPES.register(modEventBus);
	}

	private void clientSetup(final FMLClientSetupEvent event) {
		if (FMLLoader.getLoadingModList().getModFileById("chloride") != null)
			logger.warn("Chloride installed. may cause FPS do not display. use Xenon instead.");

		IEventBus bus = NeoForge.EVENT_BUS;
		bus.register(Ticker.INSTANCE);
		ValueRegistry.INSTANCE.init();
		TagRegistry.INSTANCE.init();
		InGameInfoCore core = InGameInfoCore.INSTANCE;
		Path configPath = FMLPaths.CONFIGDIR.get();
		Path modConfigPath = Paths.get(configPath.toAbsolutePath().toString());
		core.setConfigDirectory(modConfigPath.toFile());
		core.setConfigFile(ConfigurationHandler.configName);
		core.reloadConfig();
		event.enqueueWork(InGameInfoArgumentTypes::registerArgumentTypes);
	}
}
