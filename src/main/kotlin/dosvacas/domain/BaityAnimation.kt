package dosvacas.domain

/**
 * La animación de las «baitys»: el emote «baityBaitychiquito2», 54 fotogramas de 40 ms en bucle.
 * El juego va a 20 ticks por segundo (50 ms), así que cada tick avanza 1,25 fotogramas.
 */
object BaityAnimation {
    const val FRAMES = 54
    const val FRAME_MS = 40
    const val TICK_MS = 50

    /** El fotograma que toca tras [ageTicks] ticks, desde el primero. */
    fun frameAt(ageTicks: Int): Int = (ageTicks * TICK_MS / FRAME_MS) % FRAMES
}
