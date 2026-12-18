package dosvacas.client

import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.blaze3d.vertex.VertexConsumer
import dosvacas.DosVacas
import dosvacas.domain.BaityCows
import net.minecraft.client.model.animal.cow.CowModel
import net.minecraft.client.renderer.SubmitNodeCollector
import net.minecraft.client.renderer.entity.RenderLayerParent
import net.minecraft.client.renderer.entity.layers.RenderLayer
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState
import net.minecraft.client.renderer.rendertype.RenderType
import net.minecraft.client.renderer.rendertype.RenderTypes
import net.minecraft.client.renderer.texture.OverlayTexture

/**
 * Baity's face: a flat picture in front of a calf's head that turns with it. Only the front
 * shows (culled), so it cannot be seen from behind.
 */
class BaityFaceLayer<S : LivingEntityRenderState>(
    parent: RenderLayerParent<S, CowModel>,
    private val entityTypeId: String,
) : RenderLayer<S, CowModel>(parent) {

    override fun submit(poseStack: PoseStack, submitNodeCollector: SubmitNodeCollector, lightCoords: Int, state: S, yRot: Float, xRot: Float) {
        if (!BaityCows.showsFace(entityTypeId, state.isBaby) || state.isInvisible) return
        poseStack.pushPose()
        parentModel.head.translateAndRotate(poseStack)
        poseStack.translate(0.0f, CENTER_Y, FRONT_Z)
        submitNodeCollector.submitCustomGeometry(poseStack, RENDER_TYPE) { pose, buffer ->
            val half = SIZE / 2
            // Model space: y points down and the face looks towards -z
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

    companion object {
        val TEXTURE = DosVacas.id("textures/entity/baity_face.png")
        private val RENDER_TYPE: RenderType = RenderTypes.entityCutoutCull(TEXTURE)

        // In blocks, from the head's pivot. To be tuned with the real picture (docs/idea.md).
        /** Side of the square picture: about the height of a calf. */
        const val SIZE = 0.75f
        /** Centre of the baby head box (y from -4.569 to 1.431 pixels). */
        const val CENTER_Y = -1.569f / 16
        /** Just in front of the snout (z = -5.8333 pixels). */
        const val FRONT_Z = -6.0f / 16
    }
}
