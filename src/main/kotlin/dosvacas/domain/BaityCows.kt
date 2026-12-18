package dosvacas.domain

/**
 * Las reglas del mod, sin Minecraft: qué animales cuentan como «vacas» y qué les pasa.
 * Los animales llegan por su id de tipo de entidad (`minecraft:cow`). Ver docs/idea.md.
 */
object BaityCows {
    /** Vaca (con sus variantes templada, cálida y fría, que son el mismo tipo) y champiñaca. */
    val COWS: Set<String> = setOf("minecraft:cow", "minecraft:mooshroom")

    fun isCow(entityTypeId: String): Boolean = entityTypeId in COWS

    /** Los corazones de las vacas son «baitys»; los demás animales siguen con corazones. */
    fun replacesHearts(entityTypeId: String): Boolean = isCow(entityTypeId)

    /** «Imagina que tienes 2 vacas» suena al nacer un ternero, una vez por cría. */
    fun playsAudioOnBirth(entityTypeId: String): Boolean = isCow(entityTypeId)

    /** Todos los terneros llevan la cara, nazcan como nazcan, hasta hacerse adultos. */
    fun showsFace(entityTypeId: String, isBaby: Boolean): Boolean = isCow(entityTypeId) && isBaby
}
