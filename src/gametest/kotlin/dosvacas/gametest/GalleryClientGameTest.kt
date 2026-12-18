package dosvacas.gametest

import com.mojang.blaze3d.platform.InputConstants
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext
import net.minecraft.world.entity.animal.Animal
import net.minecraft.world.phys.AABB

/**
 * Not a check: takes the pictures of the Modrinth gallery (docs/media/, gallery.tsv) without the
 * HUD, into `screenshots/`. Frames named `galeria-baitys-NN` are joined into a GIF afterwards.
 */
class GalleryClientGameTest : FabricClientGameTest {
    override fun runTest(context: ClientGameTestContext) {
        context.getInput().resizeWindow(1280, 720)
        context.worldBuilder().create().use { world ->
            val server = world.server
            server.runCommand("time set noon")
            server.runCommand("weather clear")
            context.getInput().pressKey(InputConstants.KEY_F1) // hide the HUD

            // Two cows in love, looking at the player
            server.runCommand("tp @p 0.5 -60 0.5 0 12")
            summon(server, "cow", -0.4, 3.2, "{}")
            summon(server, "cow", 1.4, 3.2, "{}")
            context.waitTicks(40)
            inLove(server)
            context.waitTicks(10)
            for (frame in 0 until 30) {
                if (frame % 8 == 0) hearts(server)
                context.waitTicks(1)
                context.takeScreenshot("galeria-baitys-%02d".format(frame))
            }
            hearts(server)
            context.waitTicks(5)
            context.takeScreenshot("galeria-dos-vacas")

            // Calves: Baity's face until they grow up
            animals(server) { it.discard() } // no death smoke
            summon(server, "cow", 0.0, 2.9, "{Age:-24000}")
            summon(server, "mooshroom", 1.0, 2.9, "{Age:-24000,Type:\"red\"}")
            server.runCommand("tp @p 0.5 -60 0.5 0 22")
            context.waitTicks(40) // the baitys of the previous picture fly away
            // A still mob's body turn is worked out on the client every tick: face them to the
            // camera right before the picture
            context.runOnClient<RuntimeException> { mc ->
                mc.level!!.entitiesForRendering().filterIsInstance<Animal>().forEach {
                    it.yBodyRot = 180f; it.yBodyRotO = 180f; it.yHeadRot = 180f; it.yHeadRotO = 180f
                }
            }
            context.takeScreenshot("galeria-terneros")
        }
    }

    private fun animals(server: TestServerContext, action: (Animal) -> Unit) = server.runOnServer<RuntimeException> { s ->
        s.overworld().getEntities(null, AABB(-10.0, -70.0, -10.0, 10.0, -50.0, 10.0)).filterIsInstance<Animal>().forEach(action)
    }

    private fun inLove(server: TestServerContext) = animals(server) { it.setInLove(null) }

    /** The particles vanilla shows when an animal falls in love (entity event 18). */
    private fun hearts(server: TestServerContext) = server.runOnServer<RuntimeException> { s ->
        val level = s.overworld()
        level.getEntities(null, AABB(-10.0, -70.0, -10.0, 10.0, -50.0, 10.0)).filterIsInstance<Animal>()
            .forEach { level.broadcastEntityEvent(it, 18.toByte()) }
    }

    private fun summon(server: TestServerContext, type: String, x: Double, z: Double, nbt: String) {
        val data = nbt.removeSuffix("}").let { if (it == "{") "{" else "$it," } + "NoAI:1b,Rotation:[180f,0f]}"
        server.runCommand("summon $type $x -60 $z $data")
    }
}
