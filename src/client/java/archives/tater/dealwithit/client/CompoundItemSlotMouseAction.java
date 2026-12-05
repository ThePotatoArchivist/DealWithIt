package archives.tater.dealwithit.client;

import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import com.google.common.collect.ImmutableList;

import java.util.List;

public class CompoundItemSlotMouseAction implements ItemSlotMouseAction {
    public final List<ItemSlotMouseAction> actions;

    public CompoundItemSlotMouseAction(List<ItemSlotMouseAction> actions) {
        this.actions = actions;
    }

    public CompoundItemSlotMouseAction(ImmutableList.Builder<ItemSlotMouseAction> actions) {
        this(actions.build());
    }

    public void add(ItemSlotMouseAction action) {
        actions.add(action);
    }

    @Override
    public boolean matches(Slot slot) {
        for (var action : actions)
            if (action.matches(slot))
                return true;
        return false;
    }

    @Override
    public boolean onMouseScrolled(double scrollX, double scrollY, int slotIndex, ItemStack itemStack) {
        for (var action : actions)
            if (action.onMouseScrolled(scrollX, scrollY, slotIndex, itemStack))
                return true;
        return false;
    }

    @Override
    public void onStopHovering(Slot hoveredSlot) {
        for (var action : actions)
            if (action.matches(hoveredSlot))
                action.onStopHovering(hoveredSlot);
    }

    @Override
    public void onSlotClicked(Slot slot, ContainerInput containerInput) {
        for (var action : actions)
            if (action.matches(slot))
                action.onSlotClicked(slot, containerInput);
    }
}
