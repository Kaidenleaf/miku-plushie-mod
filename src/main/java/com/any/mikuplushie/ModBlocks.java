package com.any.mikuplushie;

import com.any.mikuplushie.block.MikuPlushieBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {

    public static final Block MIKU_PLUSH_BR = register("miku_plush_br",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_BA = register("miku_plush_br_ba",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BIK = register("miku_plush_bik",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_BEACH = register("miku_plush_br_beach",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_BRAID = register("miku_plush_br_braid",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_BA_DRUM = register("miku_plush_br_ba_drum",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_PA = register("miku_plush_br_pa",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_SP = register("miku_plush_br_sp",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_MG = register("miku_plush_br_mg",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_BROWN_BRO = register("miku_plush_br_brown_bro",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_ELECTRICIAN = register("miku_plush_br_electrician",
            MikuPlushieBlock::new,
            AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
            false);

    public static final Block MIKU_PLUSH_BR_BIK_ORANGE = register("miku_plush_br_bik_orange", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_BR_AM = register("miku_plush_br_am", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_BR_FUT_FLA = register("miku_plush_br_fut_fla", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_BR_FUT_CAM = register("miku_plush_br_fut_cam", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_BR_GO = register("miku_plush_br_go", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_BR_SCHOOL_PE = register("miku_plush_br_school_pe", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_BR_FUT_CRVG = register("miku_plush_br_fut_crvg", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_BR_RS = register("miku_plush_br_rs", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_FROG = register("miku_plush_frog", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_MUSHROOM = register("miku_plush_mushroom", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_SENBONZAKURA = register("miku_plush_senbonzakura", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_URAOTOMELOVERS = register("miku_plush_uraotomelovers", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_PERSONADANCING = register("miku_plush_personadancing", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_HELLOPLANET = register("miku_plush_helloplanet", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_HACHUNE = register("miku_plush_hachune", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_ZATSUNE = register("miku_plush_zatsune", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_INFINITY = register("miku_plush_infinity", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_VAMPIRE = register("miku_plush_vampire", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_WEREWOMAN = register("miku_plush_werewoman", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_JASON = register("miku_plush_jason", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_MICHAEL_MYERS = register("miku_plush_michael_myers", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_PUMPKIN = register("miku_plush_pumpkin", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_GHOSTFACE = register("miku_plush_ghostface", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);
    public static final Block MIKU_PLUSH_FRANKENSTEIN = register("miku_plush_frankenstein", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_MUMMY = register("miku_plush_mummy", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.BONE).nonOpaque(), false);

    public static final Block MIKU_PLUSH_GHOST = register("miku_plush_ghost", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.GLASS).nonOpaque(), false);

    public static final Block MIKU_PLUSH_PATATI = register("miku_plush_patati", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_PATATA = register("miku_plush_patata", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_DEVIL = register("miku_plush_devil", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.NETHERRACK).nonOpaque(), false);

    public static final Block MIKU_PLUSH_WITCH = register("miku_plush_witch", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_SANTA = register("miku_plush_santa", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_REINDEER = register("miku_plush_reindeer", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_SANTA_ELF = register("miku_plush_santa_elf", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_XMAS_TREE = register("miku_plush_xmas_tree", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block AIKO_PLUSH = register("aiko_plush", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block TETO_PLUSH = register("teto_plush", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block AKITA_NERU_PLUSH = register("akita_neru_plush", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH = register("miku_plush", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block RIN_PLUSH = register("rin_plush", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block LEN_PLUSH = register("len_plush", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_SONIC_CROSSWORLDS = register("miku_plush_sonic_crossworlds", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_FORTNITE_NEKO = register("miku_plush_fortnite_neko", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_V4 = register("miku_plush_v4", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_MESMERIZER = register("miku_plush_mesmerizer", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block TETO_PLUSH_MESMERIZER = register("teto_plush_mesmerizer", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_SONIC = register("miku_plush_sonic", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block TETO_PLUSH_SHADOW = register("teto_plush_shadow", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block AKITA_NERU_PLUSH_TAILS = register("akita_neru_plush_tails", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block TETO_PLUSH_BIRDBRAIN = register("teto_plush_birdbrain", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_DIGITAL_STARS_2025 = register("miku_plush_digital_stars_2025", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_ROTTEN_GIRL = register("miku_plush_rotten_girl", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block TETO_PLUSH_REGRET_ROCK = register("teto_plush_regret_rock", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_PSYCHO_MODE = register("miku_plush_psycho_mode", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_DONT_BELIEVE_IN_T = register("miku_plush_dont_believe_in_t", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block TETO_PLUSH_DONT_BELIEVE_IN_T = register("teto_plush_dont_believe_in_t", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block TETO_PLUSH_LIAR_DANCER = register("teto_plush_liar_dancer", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_STATIC = register("miku_plush_static", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block MIKU_PLUSH_MOCHIMOCHI = register("miku_plush_mochimochi", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);

    public static final Block TETO_PLUSH_WHATCHACALLITSNAME = register("teto_plush_whatchacallitsname", MikuPlushieBlock::new, AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(), false);
    public static final Block MIKU_PLUSH_MONITORING =
            register("miku_plush_monitoring",
                    MikuPlushieBlock::new,
                    AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
                    false);

    public static final Block KONOHA_PLUSH =
            register("konoha_plush",
                    MikuPlushieBlock::new,
                    AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
                    false);

    public static final Block LUKA_PLUSH =
            register("luka_plush",
                    MikuPlushieBlock::new,
                    AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
                    false);

//    public static final Block TETO_PLUSH_LOBSTER = register(
//        new MikuPlushieBlock(AbstractBlock.Settings.copy(Blocks.FLOWER_POT)
//            .sounds(BlockSoundGroup.WOOL)
//            .nonOpaque()
//        ),
//        "teto_plush_lobster",
//        false
//    );
    public static final Block TETO_PLUSH_SOME_MORE_OF_THAT_SONG =
            register("teto_plush_some_more_of_that_song",
                    MikuPlushieBlock::new,
                    AbstractBlock.Settings.copy(Blocks.FLOWER_POT).sounds(BlockSoundGroup.WOOL).nonOpaque(),
                    false);

    private static Block register(String name, Function<AbstractBlock.Settings, Block> blockFactory, AbstractBlock.Settings settings, boolean shouldRegisterItem) {
        // Create a registry key for the block
        RegistryKey<Block> blockKey = keyOfBlock(name);
        // Create the block instance
        Block block = blockFactory.apply(settings.registryKey(blockKey));

        // Sometimes, you may not want to register an item for the block.
        // Eg: if it's a technical block like `minecraft:moving_piston` or `minecraft:end_gateway`
        if (shouldRegisterItem) {
            // Items need to be registered with a different type of registry key, but the ID
            // can be the same.
            RegistryKey<Item> itemKey = keyOfItem(name);

            BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey());
            Registry.register(Registries.ITEM, itemKey, blockItem);
        }

        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static RegistryKey<Block> keyOfBlock(String name) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(MikuPlushie.MOD_ID, name));
    }

    private static RegistryKey<Item> keyOfItem(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MikuPlushie.MOD_ID, name));
    }

    public static void initialize() {
    }
}
