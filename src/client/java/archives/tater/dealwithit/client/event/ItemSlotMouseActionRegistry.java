package archives.tater.dealwithit.client.event;

import archives.tater.dealwithit.client.CompoundItemSlotMouseAction;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ItemSlotMouseAction;

import com.google.common.collect.ImmutableList;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class ItemSlotMouseActionRegistry {

    private static final List<Factory> REGISTERED_FACTORIES = new ArrayList<>();

    public static void register(Factory factory) {
        REGISTERED_FACTORIES.add(factory);
    }

    @ApiStatus.Internal
    public static ItemSlotMouseAction wrapAction(Minecraft minecraft, ItemSlotMouseAction original) {
        var builder = ImmutableList.<ItemSlotMouseAction>builder();
        if (original instanceof CompoundItemSlotMouseAction compoundAction)
            builder.addAll(compoundAction.actions);
        else
            builder.add(original);

        for (var factory : REGISTERED_FACTORIES) {
            var action = factory.create(minecraft);
            if (action != null) builder.add(action);
        }

        return new CompoundItemSlotMouseAction(builder);
    }

    @FunctionalInterface
    public interface Factory {
        @Nullable ItemSlotMouseAction create(Minecraft minecraft);
    }
}
