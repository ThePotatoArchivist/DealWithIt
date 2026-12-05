package archives.tater.dealwithit.client.mixin;

import archives.tater.dealwithit.client.event.ItemSlotMouseActionRegistry;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin {

    @Mutable
    @Shadow
    @Final
    private ItemSlotMouseAction itemSlotMouseAction;

    @Inject(
            method = "<init>",
            at = @At("TAIL")
    )
    private void registerItemSlotMouseActions(Slot slot, Minecraft minecraft, int containerWidth, int leftPos, int topPos, SlotWidget.TooltipProvider tooltipProvider, CallbackInfo ci) {
        itemSlotMouseAction = ItemSlotMouseActionRegistry.wrapAction(minecraft, itemSlotMouseAction);
    }
}
