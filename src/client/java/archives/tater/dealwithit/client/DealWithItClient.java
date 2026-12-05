package archives.tater.dealwithit.client;

import archives.tater.dealwithit.DealWithIt;
import archives.tater.dealwithit.client.atlas.CartesianComposite;
import archives.tater.dealwithit.client.event.ItemSlotMouseActionRegistry;
import archives.tater.dealwithit.client.render.block.entity.CardStackRenderer;
import archives.tater.dealwithit.client.render.item.model.ComponentModel;
import archives.tater.dealwithit.client.render.item.property.CardStackCount;
import archives.tater.dealwithit.client.render.item.special.CardSpecialRenderer;
import archives.tater.dealwithit.client.render.item.special.CardStackCountSpecialRenderer;
import archives.tater.dealwithit.client.render.item.special.CardStackSpecialRenderer;
import archives.tater.dealwithit.registry.DealWithItBlockEntities;
import archives.tater.dealwithit.registry.DealWithItComponents;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;

public class DealWithItClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		DealWithItAtlases.init();

		BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, DealWithItBlockEntities.CARD_STACK, CardStackRenderer::new);

		Registry.register(BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, DealWithIt.id("card_stack_count"), CardStackCount.CODEC);
		Registry.register(BuiltInClientRegistries.ITEM_MODEL_TYPE, DealWithIt.id("component"), ComponentModel.Unbaked.CODEC);
		Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, DealWithIt.id("card"), CardSpecialRenderer.Unbaked.CODEC);
		Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, DealWithIt.id("card_stack"), CardStackSpecialRenderer.Unbaked.CODEC);
		Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, DealWithIt.id("card_stack_count"), CardStackCountSpecialRenderer.Unbaked.CODEC);
		Registry.register(BuiltInClientRegistries.SPRITE_SOURCE_TYPE, DealWithIt.id("cartesian_composite"), CartesianComposite.CODEC);

		ItemComponentTooltipProviderRegistry.addFirst(DealWithItComponents.DECK_CONTENTS);
		ItemComponentTooltipProviderRegistry.addFirst(DealWithItComponents.CARD);

		ItemSlotMouseActionRegistry.register(CardStackMouseAction::new);
	}
}