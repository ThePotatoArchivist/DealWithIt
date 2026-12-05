package archives.tater.dealwithit.registry;

import archives.tater.dealwithit.DealWithIt;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

public interface DealWithItBlockSounds {
    ResourceKey<BlockSoundSet> CARD_STACK = create("card_stack");

    private static ResourceKey<BlockSoundSet> create(String path) {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, DealWithIt.id(path));
    }

    static void bootstrap(BootstrapContext<BlockSoundSet> registry) {
        registry.register(CARD_STACK, new BlockSoundSet(DealWithItSounds.CARD_STACK));
    }
}
