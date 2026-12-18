package dosvacas.client

/** A render state that knows whether its cow is in love (LivingEntityRenderStateMixin). */
interface InLoveRenderState {
    fun dosVacasInLove(): Boolean
    fun dosVacasSetInLove(inLove: Boolean)
}
