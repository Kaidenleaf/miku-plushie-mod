package com.any.mikuplushie;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.RenderLayer;

@Environment(EnvType.CLIENT)
public class MikuPlushieClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_BA, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BIK, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_BEACH, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_BRAID, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_BA_DRUM, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_PA, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_SP, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_MG, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_BROWN_BRO, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_ELECTRICIAN, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_BIK_ORANGE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_AM, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_FUT_FLA, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_FUT_CAM, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_GO, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_SCHOOL_PE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_FUT_CRVG, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_BR_RS, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_FROG, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_MUSHROOM, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_SENBONZAKURA, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_URAOTOMELOVERS, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_PERSONADANCING, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_HELLOPLANET, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_HACHUNE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_ZATSUNE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_INFINITY, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_VAMPIRE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_WEREWOMAN, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_JASON, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_MICHAEL_MYERS, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_PUMPKIN, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_GHOSTFACE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_FRANKENSTEIN, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_MUMMY, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_PATATI, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_PATATA, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_DEVIL, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_WITCH, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_SANTA, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_REINDEER, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_SANTA_ELF, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_XMAS_TREE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_SONIC_CROSSWORLDS, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_FORTNITE_NEKO, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_V4, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_MESMERIZER, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_SONIC, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_DIGITAL_STARS_2025, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_ROTTEN_GIRL, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_PSYCHO_MODE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_DONT_BELIEVE_IN_T, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_STATIC, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_MOCHIMOCHI, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_MONITORING, BlockRenderLayer.CUTOUT);

		BlockRenderLayerMap.putBlock(ModBlocks.AIKO_PLUSH, BlockRenderLayer.CUTOUT);

		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_MESMERIZER, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_SHADOW, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_BIRDBRAIN, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_REGRET_ROCK, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_DONT_BELIEVE_IN_T, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_LIAR_DANCER, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_WHATCHACALLITSNAME, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_SOME_MORE_OF_THAT_SONG, BlockRenderLayer.CUTOUT);
//		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_LOBSTER, BlockRenderLayer.CUTOUT);

		BlockRenderLayerMap.putBlock(ModBlocks.AKITA_NERU_PLUSH, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(ModBlocks.AKITA_NERU_PLUSH_TAILS, BlockRenderLayer.CUTOUT);

		BlockRenderLayerMap.putBlock(ModBlocks.RIN_PLUSH, BlockRenderLayer.CUTOUT);

		BlockRenderLayerMap.putBlock(ModBlocks.LEN_PLUSH, BlockRenderLayer.CUTOUT);

		BlockRenderLayerMap.putBlock(ModBlocks.LUKA_PLUSH, BlockRenderLayer.CUTOUT);

		BlockRenderLayerMap.putBlock(ModBlocks.KONOHA_PLUSH, BlockRenderLayer.CUTOUT);



		//TRANSLUCENT
		BlockRenderLayerMap.putBlock(ModBlocks.MIKU_PLUSH_GHOST, BlockRenderLayer.TRANSLUCENT);
//		BlockRenderLayerMap.putBlock(ModBlocks.TETO_PLUSH_WHATCHACALLITSNAME, RenderLayer.getTranslucent());

	}
}
