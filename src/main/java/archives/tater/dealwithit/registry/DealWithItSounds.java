package archives.tater.dealwithit.registry;

import archives.tater.dealwithit.DealWithIt;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;

import java.util.Optional;

public interface DealWithItSounds {

    BlockSoundCollection<Optional<Holder<SoundEvent>>> CARD_STACK = BlockSoundCollection.createIdsForBlockSoundSet(DealWithItBlockSounds.CARD_STACK)
            .map(DealWithItSounds::registerOptional);

    SoundEvent CARD_STACK_PLACE = CARD_STACK.placeSound().orElseThrow().value();
    SoundEvent CARD_STACK_SHUFFLE = register("block.card_stack.shuffle");
    SoundEvent CARD_STACK_PICKUP = register("block.card_stack.pickup");
    SoundEvent CARD_BOX_INSERT = register("item.card_box.insert");
    SoundEvent CARD_BOX_INSERT_FAIL = register("item.card_box.insert.fail");
    SoundEvent CARD_FLIP = register("item.card.flip");

    private static SoundEvent register(String path) {
        return register(DealWithIt.id(path));
    }

    private static SoundEvent register(Identifier id) {
        return Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id)
        );
    }

    private static Optional<Holder<SoundEvent>> registerOptional(Identifier id) {
        return Optional.of(registerHolder(id));
    }

    private static Holder<SoundEvent> registerHolder(Identifier id) {
        return Registry.registerForHolder(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id)
        );
    }

    static void init() {

    }
}
