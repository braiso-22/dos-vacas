package examplemod

//? if fabric {
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.fabricmc.api.ModInitializer

object ExampleModFabric : ModInitializer {
    override fun onInitialize() {
        ExampleMod.init()
        ModContent.registerDataComponents { id, type -> Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id, type) }
        ModContent.registerItems { key, item -> Registry.register(BuiltInRegistries.ITEM, key, item) }
    }
}
//?}
