package dosvacas.gametest

import dosvacas.BaityCow
import dosvacas.ModContent
import net.fabricmc.fabric.api.gametest.v1.GameTest
import net.minecraft.core.BlockPos
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.gametest.framework.GameTestHelper
// Entity types moved to EntityTypes in 26.2
//? if >=26.2 {
import net.minecraft.world.entity.EntityTypes
//?} else {
/*import net.minecraft.world.entity.EntityType as EntityTypes
*///?}
import net.minecraft.world.entity.animal.Animal

/** End-to-end tests in a real server. Requirements: docs/requisitos/. */
class DosVacasGameTests {
    @GameTest
    fun cowsAndMooshroomsShowBaitysInsteadOfHearts(helper: GameTestHelper) {
        val cow = helper.spawn(EntityTypes.COW, BlockPos(1, 1, 1))
        val mooshroom = helper.spawn(EntityTypes.MOOSHROOM, BlockPos(3, 1, 1))
        val pig = helper.spawn(EntityTypes.PIG, BlockPos(5, 1, 1))

        helper.assertTrue(BaityCow.particleFor(cow, ParticleTypes.HEART) === ModContent.BAITY, "a cow shows baitys")
        helper.assertTrue(BaityCow.particleFor(mooshroom, ParticleTypes.HEART) === ModContent.BAITY, "a mooshroom shows baitys")
        helper.assertTrue(BaityCow.particleFor(pig, ParticleTypes.HEART) === ParticleTypes.HEART, "a pig keeps its hearts")
        helper.assertTrue(BaityCow.particleFor(cow, ParticleTypes.SMOKE) === ParticleTypes.SMOKE, "other particles of a cow stay")
        helper.succeed()
    }

    @GameTest(maxTicks = 400)
    fun twoCowsInLoveHaveACalf(helper: GameTestHelper) {
        val parents = listOf(BlockPos(2, 1, 2), BlockPos(4, 1, 2)).map { helper.spawn(EntityTypes.COW, it) }
        parents.forEach { it.setInLove(null) }

        helper.succeedWhen {
            val calves = helper.getEntities(EntityTypes.COW).filter { it.isBaby }
            helper.assertTrue(calves.size == 1, "one calf is born, found ${calves.size}")
            helper.assertTrue(parents.none(Animal::isInLove), "the parents are no longer in love")
        }
    }

    @GameTest(maxTicks = 400)
    fun cowsTellTheClientWhileTheyAreInLove(helper: GameTestHelper) {
        val parents = listOf(BlockPos(2, 1, 2), BlockPos(4, 1, 2)).map { helper.spawn(EntityTypes.COW, it) }
        parents.forEach { it.setInLove(null) }

        helper.runAfterDelay(2) {
            helper.assertTrue(parents.all { BaityCow.isInLove(it) }, "in love after the wheat")
            helper.succeedWhen {
                helper.assertTrue(helper.getEntities(EntityTypes.COW).any { it.isBaby }, "a calf is born")
                helper.assertTrue(parents.none { BaityCow.isInLove(it) }, "no longer in love after breeding")
            }
        }
    }

    @GameTest
    fun mooshroomsTellTheClientWhenTheirLoveRunsOut(helper: GameTestHelper) {
        val mooshroom = helper.spawn(EntityTypes.MOOSHROOM, BlockPos(2, 1, 2))
        mooshroom.setInLove(null)
        helper.runAfterDelay(2) {
            helper.assertTrue(BaityCow.isInLove(mooshroom), "in love after the wheat")
            mooshroom.resetLove()
            helper.runAfterDelay(2) {
                helper.assertFalse(BaityCow.isInLove(mooshroom), "no longer in love")
                helper.succeed()
            }
        }
    }
}
