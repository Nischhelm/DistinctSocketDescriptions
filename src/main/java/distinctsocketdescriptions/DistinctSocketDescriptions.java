package distinctsocketdescriptions;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
        modid = DistinctSocketDescriptions.MODID,
        name = DistinctSocketDescriptions.MODNAME,
        version = DistinctSocketDescriptions.VERSION,
        dependencies = "required-after:socketed;required-after:distinctdamagedescriptions;required-after:fermiumbooter@[1.6.4,)"
)
public class DistinctSocketDescriptions {
    public static final String MODID = "distinctsocketdescriptions";
    public static final String MODNAME = "Distinct Socket Descriptions";
    public static final String VERSION = "1.0.0" ;
    public static Logger LOGGER = LogManager.getLogger();
}
