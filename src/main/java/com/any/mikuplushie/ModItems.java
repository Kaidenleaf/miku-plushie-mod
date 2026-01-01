package com.any.mikuplushie;

import com.any.mikuplushie.item.MikuPlushieBlockItem;
import com.any.mikuplushie.item.ModFoodComponents;
import com.any.mikuplushie.item.PlushToolMaterial;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import java.util.function.Function;

public class ModItems {

	public static final RegistryKey<ItemGroup> MIKU_GROUP_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(),
		Identifier.of(MikuPlushie.MOD_ID, "item_group"));
	public static final ItemGroup MIKU_GROUP = FabricItemGroup.builder()
		.icon(() -> new ItemStack(ModItems.MIKU_PLUSH))
		.displayName(Text.translatable("item.group.miku_plushies"))
		.build();

    public static final Item CANUDINHO =
            register("canudinho", Item::new, new Item.Settings().rarity(Rarity.RARE));
    public static final Item BAGUETTE =
            register("baguette", Item::new, new Item.Settings().food(ModFoodComponents.BAGUETTE));
    public static final Item MIKU_PLUSH_BR =
            register("miku_plush_br", settings -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR, settings), new Item.Settings());
    public static final Item MIKU_PLUSH_BR_BA =
            register("miku_plush_br_ba", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_BA, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BIK =
            register("miku_plush_bik", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BIK, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_BEACH =
            register("miku_plush_br_beach", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_BEACH, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_BRAID =
            register("miku_plush_br_braid", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_BRAID, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_BA_DRUM =
            register("miku_plush_br_ba_drum", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_BA_DRUM, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_PA =
            register("miku_plush_br_pa", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_PA, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_SP =
            register("miku_plush_br_sp", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_SP, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_MG =
            register("miku_plush_br_mg", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_MG, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_BROWN_BRO =
            register("miku_plush_br_brown_bro", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_BROWN_BRO, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_ELECTRICIAN =
            register("miku_plush_br_electrician", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_ELECTRICIAN, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_BIK_ORANGE =
            register("miku_plush_br_bik_orange", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_BIK_ORANGE, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_AM =
            register("miku_plush_br_am", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_AM, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_FUT_FLA =
            register("miku_plush_br_fut_fla", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_FUT_FLA, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_FUT_CAM =
            register("miku_plush_br_fut_cam", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_FUT_CAM, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_GO =
            register("miku_plush_br_go", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_GO, s), new Item.Settings());

    public static final Item MIKU_PLUSH_BR_SCHOOL_PE =
            register("miku_plush_br_school_pe", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_SCHOOL_PE, s), new Item.Settings());
    public static final Item MIKU_PLUSH_BR_FUT_CRVG =
            register("miku_plush_br_fut_crvg", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_FUT_CRVG, s), new Item.Settings());
    public static final Item MIKU_PLUSH_BR_RS =
            register("miku_plush_br_rs", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_BR_RS, s), new Item.Settings());
    public static final Item MIKU_PLUSH_FROG =
            register("miku_plush_frog", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_FROG, s), new Item.Settings());
    public static final Item MIKU_PLUSH_MUSHROOM =
            register("miku_plush_mushroom", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_MUSHROOM, s), new Item.Settings());
    public static final Item MIKU_PLUSH_SENBONZAKURA =
            register("miku_plush_senbonzakura", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_SENBONZAKURA, s), new Item.Settings());
    public static final Item MIKU_PLUSH_URAOTOMELOVERS =
            register("miku_plush_uraotomelovers", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_URAOTOMELOVERS, s), new Item.Settings());
    public static final Item MIKU_PLUSH_PERSONADANCING =
            register("miku_plush_personadancing", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_PERSONADANCING, s), new Item.Settings());
    public static final Item MIKU_PLUSH_HELLOPLANET =
            register("miku_plush_helloplanet", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_HELLOPLANET, s), new Item.Settings());
    public static final Item MIKU_PLUSH_HACHUNE =
            register("miku_plush_hachune", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_HACHUNE, s), new Item.Settings());
    public static final Item MIKU_PLUSH_ZATSUNE =
            register("miku_plush_zatsune", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_ZATSUNE, s), new Item.Settings());
    public static final Item MIKU_PLUSH_INFINITY =
            register("miku_plush_infinity", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_INFINITY, s), new Item.Settings());
    public static final Item MIKU_PLUSH_VAMPIRE =
            register("miku_plush_vampire", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_VAMPIRE, s), new Item.Settings());
    public static final Item MIKU_PLUSH_WEREWOMAN =
            register("miku_plush_werewoman", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_WEREWOMAN, s), new Item.Settings());
    public static final Item MIKU_PLUSH_JASON =
            register("miku_plush_jason", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_JASON, s), new Item.Settings());
    public static final Item MIKU_PLUSH_MICHAEL_MYERS =
            register("miku_plush_michael_myers", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_MICHAEL_MYERS, s), new Item.Settings());
    public static final Item MIKU_PLUSH_PUMPKIN =
            register("miku_plush_pumpkin", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_PUMPKIN, s), new Item.Settings());
    public static final Item MIKU_PLUSH_GHOSTFACE =
            register("miku_plush_ghostface", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_GHOSTFACE, s), new Item.Settings());
    public static final Item MIKU_PLUSH_FRANKENSTEIN =
            register("miku_plush_frankenstein", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_FRANKENSTEIN, s), new Item.Settings());
    public static final Item MIKU_PLUSH_MUMMY =
            register("miku_plush_mummy", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_MUMMY, s), new Item.Settings());
    public static final Item MIKU_PLUSH_GHOST =
            register("miku_plush_ghost", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_GHOST, s), new Item.Settings());
    public static final Item MIKU_PLUSH_PATATI =
            register("miku_plush_patati", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_PATATI, s), new Item.Settings());
    public static final Item MIKU_PLUSH_PATATA =
            register("miku_plush_patata", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_PATATA, s), new Item.Settings());
    public static final Item MIKU_PLUSH_DEVIL =
            register("miku_plush_devil", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_DEVIL, s), new Item.Settings());
    public static final Item MIKU_PLUSH_WITCH =
            register("miku_plush_witch", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_WITCH, s), new Item.Settings());
    public static final Item MIKU_PLUSH_SANTA =
            register("miku_plush_santa", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_SANTA, s), new Item.Settings());
    public static final Item MIKU_PLUSH_REINDEER =
            register("miku_plush_reindeer", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_REINDEER, s), new Item.Settings());
    public static final Item MIKU_PLUSH_SANTA_ELF =
            register("miku_plush_santa_elf", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_SANTA_ELF, s), new Item.Settings());
    public static final Item MIKU_PLUSH_XMAS_TREE =
            register("miku_plush_xmas_tree", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_XMAS_TREE, s), new Item.Settings());
    public static final Item AIKO_PLUSH =
            register("aiko_plush", s -> new MikuPlushieBlockItem(ModBlocks.AIKO_PLUSH, s), new Item.Settings());
    public static final Item TETO_PLUSH =
            register("teto_plush", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH, s), new Item.Settings());

    public static final Item AKITA_NERU_PLUSH =
            register("akita_neru_plush", s -> new MikuPlushieBlockItem(ModBlocks.AKITA_NERU_PLUSH, s), new Item.Settings());
    public static final Item MIKU_PLUSH =
            register("miku_plush", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH, s), new Item.Settings());
    public static final Item RIN_PLUSH =
            register("rin_plush", s -> new MikuPlushieBlockItem(ModBlocks.RIN_PLUSH, s), new Item.Settings());
    public static final Item LEN_PLUSH =
            register("len_plush", s -> new MikuPlushieBlockItem(ModBlocks.LEN_PLUSH, s), new Item.Settings());
    public static final Item MIKU_PLUSH_SONIC_CROSSWORLDS =
            register("miku_plush_sonic_crossworlds", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_SONIC_CROSSWORLDS, s), new Item.Settings());
    public static final Item MIKU_PLUSH_FORTNITE_NEKO =
            register("miku_plush_fortnite_neko", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_FORTNITE_NEKO, s), new Item.Settings());
    public static final Item MIKU_PLUSH_V4 =
            register("miku_plush_v4", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_V4, s), new Item.Settings());
    public static final Item MIKU_PLUSH_MESMERIZER =
            register("miku_plush_mesmerizer", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_MESMERIZER, s), new Item.Settings());
    public static final Item TETO_PLUSH_MESMERIZER =
            register("teto_plush_mesmerizer", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_MESMERIZER, s), new Item.Settings());

    public static final Item MIKU_PLUSH_SONIC =
            register("miku_plush_sonic", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_SONIC, s), new Item.Settings());
    public static final Item TETO_PLUSH_SHADOW =
            register("teto_plush_shadow", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_SHADOW, s), new Item.Settings());
    public static final Item AKITA_NERU_PLUSH_TAILS =
            register("akita_neru_plush_tails", s -> new MikuPlushieBlockItem(ModBlocks.AKITA_NERU_PLUSH_TAILS, s), new Item.Settings());
    public static final Item TETO_PLUSH_BIRDBRAIN =
            register("teto_plush_birdbrain", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_BIRDBRAIN, s), new Item.Settings());

    public static final Item MIKU_PLUSH_DIGITAL_STARS_2025 =
            register("miku_plush_digital_stars_2025", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_DIGITAL_STARS_2025, s), new Item.Settings());
    public static final Item MIKU_PLUSH_ROTTEN_GIRL =
            register("miku_plush_rotten_girl", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_ROTTEN_GIRL, s), new Item.Settings());
    public static final Item TETO_PLUSH_REGRET_ROCK =
            register("teto_plush_regret_rock", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_REGRET_ROCK, s), new Item.Settings());
    public static final Item MIKU_PLUSH_PSYCHO_MODE =
            register("miku_plush_psycho_mode", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_PSYCHO_MODE, s), new Item.Settings());
    public static final Item MIKU_PLUSH_DONT_BELIEVE_IN_T =
            register("miku_plush_dont_believe_in_t", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_DONT_BELIEVE_IN_T, s), new Item.Settings());
    public static final Item TETO_PLUSH_DONT_BELIEVE_IN_T =
            register("teto_plush_dont_believe_in_t", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_DONT_BELIEVE_IN_T, s), new Item.Settings());
    public static final Item TETO_PLUSH_LIAR_DANCER =
            register("teto_plush_liar_dancer", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_LIAR_DANCER, s), new Item.Settings());
    public static final Item MIKU_PLUSH_STATIC =
            register("miku_plush_static", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_STATIC, s), new Item.Settings());
    public static final Item MIKU_PLUSH_MOCHIMOCHI =
            register("miku_plush_mochimochi", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_MOCHIMOCHI, s), new Item.Settings());
    public static final Item TETO_PLUSH_WHATCHACALLITSNAME =
            register("teto_plush_whatchacallitsname", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_WHATCHACALLITSNAME, s), new Item.Settings());
    public static final Item MIKU_PLUSH_MONITORING =
            register("miku_plush_monitoring", s -> new MikuPlushieBlockItem(ModBlocks.MIKU_PLUSH_MONITORING, s), new Item.Settings());
    public static final Item KONOHA_PLUSH =
            register("konoha_plush", s -> new MikuPlushieBlockItem(ModBlocks.KONOHA_PLUSH, s), new Item.Settings());
    public static final Item LUKA_PLUSH =
            register("luka_plush", s -> new MikuPlushieBlockItem(ModBlocks.LUKA_PLUSH, s), new Item.Settings());
    public static final Item TETO_PLUSH_SOME_MORE_OF_THAT_SONG =
            register("teto_plush_some_more_of_that_song", s -> new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_SOME_MORE_OF_THAT_SONG, s), new Item.Settings());
    /*

    // public static final Item TETO_PICKAXE_SOME_MORE_OF_THAT_SONG =
    //     register(new PickaxeItem(PlushToolMaterial.PLUSH_TOOL_MATERIAL, new Item.Settings()), "teto_pickaxe_some_more_of_that_song");
//    public static final Item TETO_PLUSH_LOBSTER =
//        register(new MikuPlushieBlockItem(ModBlocks.TETO_PLUSH_LOBSTER, new Item.Settings()), "teto_plush_lobster");


*/

    // PICKAXES
    public static final Item TETO_PICKAXE =
            register("teto_pickaxe",
                    Item::new,
                    new Item.Settings().pickaxe(PlushToolMaterial.PLUS_TOOL_MATERIAL,4.0F, -2.8F));


    public static final Item TETO_PICKAXE_MESMERIZER =
            register("teto_pickaxe_mesmerizer",
                    Item::new,
                    new Item.Settings().pickaxe(PlushToolMaterial.PLUS_TOOL_MATERIAL,4.0F, -2.8F));

    public static final Item TETO_PICKAXE_BIRDBRAIN =
            register("teto_pickaxe_birdbrain",
                    Item::new,
                    new Item.Settings().pickaxe(PlushToolMaterial.PLUS_TOOL_MATERIAL,4.0F, -2.8F));

    public static final Item TETO_PICKAXE_REGRET_ROCK =
            register("teto_pickaxe_regret_rock",
                    Item::new,
                    new Item.Settings().pickaxe(PlushToolMaterial.PLUS_TOOL_MATERIAL,4.0F, -2.8F));

    public static final Item TETO_PICKAXE_DONT_BELIEVE_IN_T =
            register("teto_pickaxe_dont_believe_in_t",
                    Item::new,
                    new Item.Settings().pickaxe(PlushToolMaterial.PLUS_TOOL_MATERIAL,4.0F, -2.8F));

    public static final Item TETO_PICKAXE_LIAR_DANCER =
            register("teto_pickaxe_liar_dancer",
                    Item::new,
                    new Item.Settings().pickaxe(PlushToolMaterial.PLUS_TOOL_MATERIAL,4.0F, -2.8F));

    public static final Item TETO_PICKAXE_SOME_MORE_OF_THAT_SONG =
            register("teto_pickaxe_some_more_of_that_song",
                    Item::new,
                    new Item.Settings().pickaxe(PlushToolMaterial.PLUS_TOOL_MATERIAL,4.0F, -2.8F));

    public static <GenericItem extends Item> GenericItem register(String name, Function<Item.Settings, GenericItem> itemFactory, Item.Settings settings) {
        // Create the item key.
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MikuPlushie.MOD_ID, name));

        // Create the item instance.
        GenericItem item = itemFactory.apply(settings.registryKey(itemKey));

        // Register the item.
        Registry.register(Registries.ITEM, itemKey, item);

        return item;
    }

	public static void initialize() {

		Registry.register(Registries.ITEM_GROUP, MIKU_GROUP_KEY, MIKU_GROUP);

		ItemGroupEvents.modifyEntriesEvent(MIKU_GROUP_KEY).register(itemGroup -> {
			itemGroup.add(ModItems.CANUDINHO);
			itemGroup.add(ModItems.BAGUETTE);

			itemGroup.add(ModItems.MIKU_PLUSH_BR);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_BA);
			itemGroup.add(ModItems.MIKU_PLUSH_BIK);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_BEACH);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_BRAID);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_BA_DRUM);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_PA);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_SP);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_MG);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_BROWN_BRO);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_ELECTRICIAN);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_BIK_ORANGE);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_AM);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_FUT_FLA);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_FUT_CAM);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_FUT_CRVG);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_GO);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_SCHOOL_PE);
			itemGroup.add(ModItems.MIKU_PLUSH_BR_RS);
			itemGroup.add(ModItems.MIKU_PLUSH_FROG);
			itemGroup.add(ModItems.MIKU_PLUSH_MUSHROOM);
			itemGroup.add(ModItems.MIKU_PLUSH_SENBONZAKURA);
			itemGroup.add(ModItems.MIKU_PLUSH_URAOTOMELOVERS);
			itemGroup.add(ModItems.MIKU_PLUSH_PERSONADANCING);
			itemGroup.add(ModItems.MIKU_PLUSH_HELLOPLANET);
			itemGroup.add(ModItems.MIKU_PLUSH_HACHUNE);
			itemGroup.add(ModItems.MIKU_PLUSH_ZATSUNE);
			itemGroup.add(ModItems.MIKU_PLUSH_INFINITY);
			itemGroup.add(ModItems.MIKU_PLUSH_VAMPIRE);
			itemGroup.add(ModItems.MIKU_PLUSH_WEREWOMAN);
			itemGroup.add(ModItems.MIKU_PLUSH_JASON);
			itemGroup.add(ModItems.MIKU_PLUSH_MICHAEL_MYERS);
			itemGroup.add(ModItems.MIKU_PLUSH_PUMPKIN);
			itemGroup.add(ModItems.MIKU_PLUSH_GHOSTFACE);
			itemGroup.add(ModItems.MIKU_PLUSH_FRANKENSTEIN);
			itemGroup.add(ModItems.MIKU_PLUSH_MUMMY);
			itemGroup.add(ModItems.MIKU_PLUSH_GHOST);
			itemGroup.add(ModItems.MIKU_PLUSH_PATATI);
			itemGroup.add(ModItems.MIKU_PLUSH_PATATA);
			itemGroup.add(ModItems.MIKU_PLUSH_DEVIL);
			itemGroup.add(ModItems.MIKU_PLUSH_WITCH);
			itemGroup.add(ModItems.MIKU_PLUSH_SANTA);
			itemGroup.add(ModItems.MIKU_PLUSH_REINDEER);
			itemGroup.add(ModItems.MIKU_PLUSH_SANTA_ELF);
			itemGroup.add(ModItems.MIKU_PLUSH_XMAS_TREE);
			itemGroup.add(ModItems.AIKO_PLUSH);
			itemGroup.add(ModItems.TETO_PLUSH);
			itemGroup.add(ModItems.AKITA_NERU_PLUSH);
			itemGroup.add(ModItems.MIKU_PLUSH);
			itemGroup.add(ModItems.RIN_PLUSH);
			itemGroup.add(ModItems.LEN_PLUSH);
			itemGroup.add(ModItems.MIKU_PLUSH_SONIC_CROSSWORLDS);
			itemGroup.add(ModItems.MIKU_PLUSH_FORTNITE_NEKO);
			itemGroup.add(ModItems.MIKU_PLUSH_V4);
			itemGroup.add(ModItems.MIKU_PLUSH_MESMERIZER);
			itemGroup.add(ModItems.TETO_PLUSH_MESMERIZER);
			itemGroup.add(ModItems.MIKU_PLUSH_SONIC);
			itemGroup.add(ModItems.TETO_PLUSH_SHADOW);
			itemGroup.add(ModItems.AKITA_NERU_PLUSH_TAILS);
			itemGroup.add(ModItems.TETO_PLUSH_BIRDBRAIN);
			itemGroup.add(ModItems.MIKU_PLUSH_DIGITAL_STARS_2025);
			itemGroup.add(ModItems.MIKU_PLUSH_ROTTEN_GIRL);
			itemGroup.add(ModItems.TETO_PLUSH_REGRET_ROCK);
			itemGroup.add(ModItems.MIKU_PLUSH_PSYCHO_MODE);
			itemGroup.add(ModItems.MIKU_PLUSH_DONT_BELIEVE_IN_T);
			itemGroup.add(ModItems.TETO_PLUSH_DONT_BELIEVE_IN_T);
			itemGroup.add(ModItems.TETO_PLUSH_LIAR_DANCER);
			itemGroup.add(ModItems.MIKU_PLUSH_STATIC);
			itemGroup.add(ModItems.MIKU_PLUSH_MOCHIMOCHI);
			itemGroup.add(ModItems.TETO_PLUSH_WHATCHACALLITSNAME);
			//itemGroup.add(ModItems.TETO_PICKAXE_WHATCHACALLITSNAME);
			itemGroup.add(ModItems.MIKU_PLUSH_MONITORING);
			itemGroup.add(ModItems.KONOHA_PLUSH);
			itemGroup.add(ModItems.LUKA_PLUSH);
            itemGroup.add(ModItems.TETO_PLUSH_SOME_MORE_OF_THAT_SONG);
//            itemGroup.add(ModItems.TETO_PLUSH_LOBSTER);

            //TETO PICXAKES
            itemGroup.add(ModItems.TETO_PICKAXE);
            itemGroup.add(ModItems.TETO_PICKAXE_MESMERIZER);
            itemGroup.add(ModItems.TETO_PICKAXE_BIRDBRAIN);
            itemGroup.add(ModItems.TETO_PICKAXE_REGRET_ROCK);
            itemGroup.add(ModItems.TETO_PICKAXE_DONT_BELIEVE_IN_T);
            itemGroup.add(ModItems.TETO_PICKAXE_LIAR_DANCER);
            itemGroup.add(ModItems.TETO_PICKAXE_SOME_MORE_OF_THAT_SONG);

		});
	}
}
