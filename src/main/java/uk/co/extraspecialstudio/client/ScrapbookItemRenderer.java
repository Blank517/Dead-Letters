package uk.co.extraspecialstudio.client;

import mod.azure.azurelib.common.model.AzBone;
import mod.azure.azurelib.common.render.item.AzItemRenderer;
import mod.azure.azurelib.common.render.item.AzItemRendererConfig;
import mod.azure.azurelib.common.render.item.AzItemRendererPipelineContext;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import uk.co.extraspecialstudio.Dead_letters;

public final class ScrapbookItemRenderer extends AzItemRenderer {
    private static final ResourceLocation SCRAPBOOK_TEXTURE = ResourceLocation.fromNamespaceAndPath(Dead_letters.MODID, "textures/item/scrapbook.png");

    public ScrapbookItemRenderer() {
        super(AzItemRendererConfig.builder(
                ResourceLocation.fromNamespaceAndPath(Dead_letters.MODID, "geo/scrapbook.geo.json"),
                SCRAPBOOK_TEXTURE
        ).setAnimatorProvider(ScrapbookItemAnimator::new)
                .setRenderType(RenderType.entityCutoutNoCull(SCRAPBOOK_TEXTURE))
                .setPrerenderEntry(context -> {
                    if (context instanceof AzItemRendererPipelineContext itemCtx
                            && itemCtx.getTransformType() == ItemDisplayContext.GUI
                            && context.bakedModel() != null) {
                        AzBone book = context.bakedModel().getBoneOrNull("book");
                        if (book != null) {
                            float openProgress = Math.min(1.0F, Math.max(0.0F, Math.abs(book.getPosX()) / 4.0F));
                            book.setPosX(0.0F);
                            if (openProgress > 0.001F) {
                                float scale = 1.0F - 0.20F * openProgress;
                                var pose = context.poseStack();
                                pose.translate(0.5F, 0.5F, 0.5F);
                                pose.scale(scale, scale, scale);
                                pose.translate(-0.5F, -0.5F, -0.5F);
                            }
                        }
                    }
                    return context;
                })
                .build());
    }
}
