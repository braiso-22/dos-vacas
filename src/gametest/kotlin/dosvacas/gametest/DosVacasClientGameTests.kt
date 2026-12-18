package dosvacas.gametest

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext
import net.minecraft.world.entity.animal.Animal

/**
 * In a real client: screenshots of the calves with Baity's face and of the «baitys», to look at
 * them (run/screenshots/). They do not compare pixels: the picture is still being tuned.
 */
class DosVacasClientGameTests : FabricClientGameTest {
    override fun runTest(context: ClientGameTestContext) {
        context.worldBuilder().create().use { world ->
            val server = world.server
            server.runCommand("time set noon")
            server.runCommand("weather clear")
            // Player looking south and a bit down; the animals 3 blocks ahead, looking at it
            server.runCommand("tp @p 0.5 -60 0.5 0 20")
            summon(server, "cow", -1.0, "{Age:-24000}")
            summon(server, "mooshroom", 0.5, "{Age:-24000,Type:\"red\"}")
            summon(server, "cow", 2.5, "{}")
            context.waitTicks(60)
            context.takeScreenshot("dos-vacas-terneros-de-frente")

            server.runCommand("tp @p -4.5 -60 3.5 -90 20")
            context.waitTicks(20)
            context.takeScreenshot("dos-vacas-terneros-de-lado")

            server.runCommand("tp @p 0.5 -60 6.5 180 20")
            context.waitTicks(20)
            context.takeScreenshot("dos-vacas-terneros-de-espaldas")

            // Breeding particles (entity event 18): baitys on the adult cow
            server.runCommand("tp @p 2.5 -60 0.5 0 20")
            context.waitTicks(20)
            server.runOnServer<RuntimeException> { s ->
                val level = s.overworld()
                level.getEntities(null, net.minecraft.world.phys.AABB(-10.0, -70.0, -10.0, 10.0, -50.0, 10.0))
                    .filterIsInstance<Animal>().filter { !it.isBaby }.forEach { level.broadcastEntityEvent(it, 18.toByte()) }
            }
            context.waitTicks(4)
            context.takeScreenshot("dos-vacas-baitys")

            // Adults in love wear the happy face
            server.runOnServer<RuntimeException> { s ->
                s.overworld().getEntities(null, net.minecraft.world.phys.AABB(-10.0, -70.0, -10.0, 10.0, -50.0, 10.0))
                    .filterIsInstance<Animal>().filter { !it.isBaby }.forEach { it.setInLove(null) }
            }
            context.waitTicks(20)
            context.takeScreenshot("dos-vacas-adulta-enamorada")
        }
    }

    private fun summon(server: TestServerContext, type: String, x: Double, nbt: String) {
        val data = nbt.removeSuffix("}").let { if (it == "{") "{" else "$it," } + "NoAI:1b,Rotation:[180f,0f]}"
        server.runCommand("summon $type $x -60 3.5 $data")
    }
}
