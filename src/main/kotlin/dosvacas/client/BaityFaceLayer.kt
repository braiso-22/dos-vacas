package dosvacas.client

import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.blaze3d.vertex.VertexConsumer
import dosvacas.DosVacas
import dosvacas.domain.BaityCows
import dosvacas.domain.BaityFace
import net.minecraft.client.model.animal.cow.CowModel
import net.minecraft.client.renderer.SubmitNodeCollector
import net.minecraft.client.renderer.entity.RenderLayerParent
import net.minecraft.client.renderer.entity.layers.RenderLayer
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState
import net.minecraft.client.renderer.rendertype.RenderType
import net.minecraft.client.renderer.rendertype.RenderTypes
import net.minecraft.client.renderer.texture.OverlayTexture

/**
 * Baity's face ([BaityFaceLayer.Look] per [BaityFace]): a flat picture in front of the head that
 * turns with it. Only the front shows (culled), so it cannot be seen from behind.
 */
class BaityFaceLayer<S : LivingEntityRenderState>(
    parent: RenderLayerParent<S, CowModel>,
    private val entityTypeId: String,
) : RenderLayer<S, CowModel>(parent) {

    override fun submit(poseStack: PoseStack, submitNodeCollector: SubmitNodeCollector, lightCoords: Int, state: S, yRot: Float, xRot: Float) {
        if (state.isInvisible) return
        val inLove = (state as InLoveRenderState).dosVacasInLove()
        val look = BaityCows.faceFor(entityTypeId, state.isBaby, inLove)?.let(LOOKS::getValue) ?: return
        poseStack.pushPose()
        parentModel.head.translateAndRotate(poseStack)
        poseStack.translate(0.0f, look.centerY, look.frontZ)
        submitNodeCollector.submitCustomGeometry(poseStack, look.renderType) { pose, buffer ->
            val half = look.size / 2
            // Model space: y points down and the face looks towards -z.
            // Counter-clockwise seen from the front (culled from behind); u grows towards -x
            vertex(buffer, pose, lightCoords, half, -half, 1f, 0f)
            vertex(buffer, pose, lightCoords, -half, -half, 0f, 0f)
            vertex(buffer, pose, lightCoords, -half, half, 0f, 1f)
            vertex(buffer, pose, lightCoords, half, half, 1f, 1f)
        }
        poseStack.popPose()
    }

    private fun vertex(buffer: VertexConsumer, pose: PoseStack.Pose, light: Int, x: Float, y: Float, u: Float, v: Float) {
        buffer.addVertex(pose, x, y, 0f)
            .setColor(-1)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(light)
            .setNormal(pose, 0f, 0f, -1f)
    }

    /** How a face is drawn. In blocks, from the head's pivot. To be tuned in the game. */
    class Look(texture: String, val size: Float, val centerY: Float, val frontZ: Float) {
        val renderType: RenderType = RenderTypes.entityCutoutCull(DosVacas.id("textures/entity/$texture.png"))
    }

    companion object {
        val LOOKS: Map<BaityFace, Look> = mapOf(
            // Baby head box: y from -4.569 to 1.431 pixels, snout at z = -5.8333
            BaityFace.CALF to Look("baity_face", size = 0.75f, centerY = -1.569f / 16, frontZ = -6.0f / 16),
            // Adult head box: the face is 8×8 pixels (x and y from -4 to 4), snout at z = -7.
            // Covers exactly the cow's face, just in front of the snout
            BaityFace.HAPPY to Look("baity_happy", size = 8f / 16, centerY = 0f, frontZ = -7.1f / 16),
        )
    }
}
