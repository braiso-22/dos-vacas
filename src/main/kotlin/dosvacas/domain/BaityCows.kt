package dosvacas.domain

/** Qué cara de Baity lleva una vaca. */
enum class BaityFace {
    /** La cabeza del avatar del canal, en los terneros hasta que crecen. */
    CALF,

    /** El emote «baityFeliz», en las adultas enamoradas hasta que crían o se les pasa. */
    HAPPY,
}

/**
 * Las reglas del mod, sin Minecraft: qué animales cuentan como «vacas» y qué les pasa.
 * Los animales llegan por su id de tipo de entidad (`minecraft:cow`). Ver docs/requisitos/vacas.md.
 */
object BaityCows {
    /** Vaca (con sus variantes templada, cálida y fría, que son el mismo tipo) y champiñaca. */
    val COWS: Set<String> = setOf("minecraft:cow", "minecraft:mooshroom")

    fun isCow(entityTypeId: String): Boolean = entityTypeId in COWS

    /** Los corazones de las vacas son «baitys»; los demás animales siguen con corazones. */
    fun replacesHearts(entityTypeId: String): Boolean = isCow(entityTypeId)

    /** «Imagina que tienes 2 vacas» suena al nacer un ternero, una vez por cría. */
    fun playsAudioOnBirth(entityTypeId: String): Boolean = isCow(entityTypeId)

    /**
     * La cara que lleva una vaca, o ninguna: los terneros (nazcan como nazcan) la del avatar; las
     * adultas enamoradas, la feliz; las demás, su cara de vaca.
     */
    fun faceFor(entityTypeId: String, isBaby: Boolean, inLove: Boolean): BaityFace? = when {
        !isCow(entityTypeId) -> null
        isBaby -> BaityFace.CALF
        inLove -> BaityFace.HAPPY
        else -> null
    }
}
