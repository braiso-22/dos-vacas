package dosvacas

import net.minecraft.resources.Identifier
import org.slf4j.Logger
import org.slf4j.LoggerFactory

/** Loader-independent entry point: both loaders call [init]. */
object DosVacas {
    const val MOD_ID = "dos_vacas"
    val VERSION = /*$ mod_version*/"0.1.0"
    val MINECRAFT = /*$ minecraft*/"26.3"

    val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)

    fun id(path: String): Identifier = Identifier.fromNamespaceAndPath(MOD_ID, path)

    fun init() {
        LOGGER.info("Imagina que tienes 2 vacas {} for Minecraft {}", VERSION, MINECRAFT)
    }
}
