package com.any.mikuplushie.datagen;

import com.any.mikuplushie.ModBlocks;
import com.any.mikuplushie.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {
                createShaped(RecipeCategory.FOOD, ModItems.CANUDINHO)
                        .pattern("p")
                        .pattern("p")
                        .input('p', Items.PAPER)
                        .criterion(hasItem(Items.PAPER), conditionsFromItem(Items.PAPER))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModItems.BAGUETTE)
                        .pattern("www")
                        .pattern("www")
                        .input('w', Items.WHEAT)
                        .criterion(hasItem(Items.WHEAT), conditionsFromItem(Items.WHEAT))
                        .offerTo(exporter);

                //AIKO
                {
                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.AIKO_PLUSH)
                            .pattern("121")
                            .pattern("131")
                            .input('1', Items.BLUE_WOOL)
                            .input('2', Items.WHITE_WOOL)
                            .input('3', Items.GREEN_WOOL)
                            .criterion(hasItem(Items.BLUE_WOOL), conditionsFromItem(Items.BLUE_WOOL))
                            .criterion(hasItem(Items.WHITE_WOOL), conditionsFromItem(Items.WHITE_WOOL))
                            .criterion(hasItem(Items.GREEN_WOOL), conditionsFromItem(Items.GREEN_WOOL))
                            .offerTo(exporter);
                }
                //NERU
                {
                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.AKITA_NERU_PLUSH)
                            .pattern("121")
                            .pattern("131")
                            .input('1', Items.YELLOW_WOOL)
                            .input('2', Items.WHITE_WOOL)
                            .input('3', Items.BROWN_WOOL)
                            .criterion(hasItem(Items.YELLOW_WOOL), conditionsFromItem(Items.YELLOW_WOOL))
                            .criterion(hasItem(Items.WHITE_WOOL), conditionsFromItem(Items.WHITE_WOOL))
                            .criterion(hasItem(Items.BROWN_WOOL), conditionsFromItem(Items.BROWN_WOOL))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.AKITA_NERU_PLUSH_TAILS)
                            .input(ModBlocks.AKITA_NERU_PLUSH)
                            .input(Items.YELLOW_WOOL)
                            .input(Items.REDSTONE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);
                }

                //RIN
                {
                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.RIN_PLUSH)
                            .pattern("121")
                            .pattern("121")
                            .input('1', Items.YELLOW_WOOL)
                            .input('2', Items.WHITE_WOOL)
                            .criterion(hasItem(Items.YELLOW_WOOL), conditionsFromItem(Items.YELLOW_WOOL))
                            .criterion(hasItem(Items.WHITE_WOOL), conditionsFromItem(Items.WHITE_WOOL))
                            .offerTo(exporter);
                }

                //LEN
                {
                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.LEN_PLUSH)
                            .pattern("121")
                            .pattern("131")
                            .input('1', Items.YELLOW_WOOL)
                            .input('2', Items.WHITE_WOOL)
                            .input('3', Items.GRAY_WOOL)
                            .criterion(hasItem(Items.YELLOW_WOOL), conditionsFromItem(Items.YELLOW_WOOL))
                            .criterion(hasItem(Items.WHITE_WOOL), conditionsFromItem(Items.WHITE_WOOL))
                            .criterion(hasItem(Items.GRAY_WOOL), conditionsFromItem(Items.GRAY_WOOL))
                            .offerTo(exporter);
                }

                //KONOHA
                {
                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.KONOHA_PLUSH)
                            .pattern("121")
                            .pattern("323")
                            .input('1', Items.WHITE_WOOL)
                            .input('2', Items.LIGHT_GRAY_WOOL)
                            .input('3', Items.LIME_WOOL)
                            .criterion(hasItem(Items.WHITE_WOOL), conditionsFromItem(Items.WHITE_WOOL))
                            .criterion(hasItem(Items.LIGHT_GRAY_WOOL), conditionsFromItem(Items.LIGHT_GRAY_WOOL))
                            .criterion(hasItem(Items.LIME_WOOL), conditionsFromItem(Items.LIME_WOOL))
                            .offerTo(exporter);
                }

                //LUKA
                {
                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.LUKA_PLUSH)
                            .pattern("121")
                            .pattern("131")
                            .input('1', Items.PINK_WOOL)
                            .input('2', Items.YELLOW_WOOL)
                            .input('3', Items.BROWN_WOOL)
                            .criterion(hasItem(Items.PINK_WOOL), conditionsFromItem(Items.PINK_WOOL))
                            .criterion(hasItem(Items.YELLOW_WOOL), conditionsFromItem(Items.YELLOW_WOOL))
                            .criterion(hasItem(Items.BROWN_WOOL), conditionsFromItem(Items.BROWN_WOOL))
                            .offerTo(exporter);
                }

                //MIKU
                {
                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH)
                            .pattern("121")
                            .pattern("131")
                            .input('1', Items.CYAN_WOOL)
                            .input('2', Items.WHITE_WOOL)
                            .input('3', Items.GRAY_WOOL)
                            .criterion(hasItem(Items.CYAN_WOOL), conditionsFromItem(Items.CYAN_WOOL))
                            .criterion(hasItem(Items.WHITE_WOOL), conditionsFromItem(Items.WHITE_WOOL))
                            .criterion(hasItem(Items.GRAY_WOOL), conditionsFromItem(Items.GRAY_WOOL))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.YELLOW_WOOL)
                            .input(Items.GREEN_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_BA)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.RED_WOOL)
                            .input(Items.WHITE_WOOL)
                            .input(Items.BLUE_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BIK)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BLUE_WOOL)
                            .input(Items.WATER_BUCKET)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_BEACH)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.YELLOW_WOOL)
                            .input(Items.GREEN_WOOL)
                            .input(Items.SAND)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_BRAID)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.YELLOW_WOOL)
                            .input(Items.GREEN_WOOL)
                            .input(Items.GLOWSTONE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_BA_DRUM)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.RED_WOOL)
                            .input(Items.WHITE_WOOL)
                            .input(Items.BLUE_WOOL)
                            .input(Items.NOTE_BLOCK)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_PA)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.CORNFLOWER)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_SP)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.RED_WOOL)
                            .input(Items.BLACK_WOOL)
                            .input(Items.GRAY_CONCRETE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_MG)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BROWN_WOOL)
                            .input(Items.RED_WOOL)
                            .input(Items.GOLD_NUGGET)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_BROWN_BRO)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BROWN_WOOL)
                            .input(Items.BLACK_WOOL)
                            .input(Items.IRON_NUGGET)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_ELECTRICIAN)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BROWN_WOOL)
                            .input(Items.BLUE_WOOL)
                            .input(Items.REDSTONE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_BIK_ORANGE)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.ORANGE_WOOL)
                            .input(Items.WATER_BUCKET)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_AM)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.GREEN_WOOL)
                            .input(Items.YELLOW_WOOL)
                            .input(Items.BLUE_WOOL)
                            .input(Items.JUNGLE_SAPLING)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_FUT_FLA)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.RED_WOOL)
                            .input(Items.BLACK_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_FUT_CAM)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.LIGHT_GRAY_WOOL)
                            .input(Items.BLACK_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_FUT_CRVG)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.BLACK_WOOL)
                            .input(Items.CARTOGRAPHY_TABLE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_GO)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.YELLOW_WOOL)
                            .input(Items.GREEN_WOOL)
                            .input(Items.LEAD)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_SCHOOL_PE)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.BLUE_WOOL)
                            .input(Items.TUBE_CORAL_FAN)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);


                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_BR_RS)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.GRAY_WOOL)
                            .input(Items.RED_WOOL)
                            .input(Items.MOSS_BLOCK)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_FROG)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.LIGHT_BLUE_WOOL)
                            .input(Items.TADPOLE_BUCKET)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_MUSHROOM)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.MOSS_BLOCK)
                            .input(Items.RED_MUSHROOM_BLOCK)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_SENBONZAKURA)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.GREEN_WOOL)
                            .input(Items.CHERRY_LOG)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_URAOTOMELOVERS)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.BLACK_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_PERSONADANCING)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.BLACK_WOOL)
                            .input(Items.NOTE_BLOCK)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_HELLOPLANET)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.LIME_WOOL)
                            .input(Items.MAGENTA_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_HACHUNE)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.LILY_OF_THE_VALLEY)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_ZATSUNE)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BLACK_WOOL, 2)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_INFINITY)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.ENDER_EYE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_VAMPIRE)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.FERMENTED_SPIDER_EYE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_WEREWOMAN)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BONE)
                            .input(Items.MUTTON)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_JASON)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BIRCH_PLANKS)
                            .input(Items.BROWN_WOOL)
                            .input(Items.IRON_SWORD)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_MICHAEL_MYERS)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BROWN_WOOL)
                            .input(Items.BLUE_WOOL)
                            .input(Items.IRON_SWORD)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_PUMPKIN)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.CARVED_PUMPKIN)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_GHOSTFACE)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BIRCH_PLANKS)
                            .input(Items.BLACK_WOOL)
                            .input(Items.IRON_SWORD)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_FRANKENSTEIN)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BROWN_WOOL)
                            .input(Items.GREEN_WOOL)
                            .input(Items.LIGHTNING_ROD)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_MUMMY)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BLACK_WOOL)
                            .input(Items.PAPER, 2)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_GHOST)
                            .pattern("121")
                            .pattern("131")
                            .input('1', Items.CYAN_STAINED_GLASS)
                            .input('2', Items.WHITE_STAINED_GLASS)
                            .input('3', Items.GRAY_STAINED_GLASS)
                            .criterion(hasItem(Items.CYAN_STAINED_GLASS), conditionsFromItem(Items.CYAN_STAINED_GLASS))
                            .criterion(hasItem(Items.WHITE_STAINED_GLASS), conditionsFromItem(Items.WHITE_STAINED_GLASS))
                            .criterion(hasItem(Items.GRAY_STAINED_GLASS), conditionsFromItem(Items.GRAY_STAINED_GLASS))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_PATATI)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.YELLOW_WOOL)
                            .input(Items.LIGHT_BLUE_WOOL)
                            .input(Items.WHITE_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_PATATA)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.YELLOW_WOOL)
                            .input(Items.LIME_WOOL)
                            .input(Items.RED_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_DEVIL)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.MAGMA_BLOCK)
                            .input(Items.NETHERRACK)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_WITCH)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.PURPLE_WOOL)
                            .input(Items.GREEN_WOOL)
                            .input(Items.STICK)
                            .input(Items.WHEAT)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_SANTA)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.RED_WOOL)
                            .input(Items.WHITE_WOOL)
                            .input(Items.SNOW_BLOCK)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);
                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_REINDEER)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BROWN_WOOL)
                            .input(Items.REDSTONE_TORCH)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_SANTA_ELF)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.LIME_WOOL)
                            .input(Items.RED_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_XMAS_TREE)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.SPRUCE_LEAVES)
                            .input(Items.RED_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_SONIC_CROSSWORLDS)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.MAGENTA_WOOL)
                            .input(Items.BLACK_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_FORTNITE_NEKO)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.PINK_WOOL)
                            .input(Items.LIGHT_BLUE_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_V4)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.IRON_INGOT)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_MESMERIZER)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.LIGHT_BLUE_WOOL, 2)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_SONIC)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BLUE_WOOL)
                            .input(Items.REDSTONE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_DIGITAL_STARS_2025)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.NOTE_BLOCK)
                            .input(Items.GOLD_NUGGET, 4)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_ROTTEN_GIRL)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.ROTTEN_FLESH)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_PSYCHO_MODE)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.AMETHYST_SHARD)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_DONT_BELIEVE_IN_T)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.LIGHT_BLUE_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_STATIC)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.YELLOW_DYE)
                            .input(Items.MAGENTA_DYE)
                            .input(Items.CYAN_DYE)
                            .input(Items.BLUE_WOOL)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_MOCHIMOCHI)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.LIGHT_BLUE_WOOL)
                            .input(Items.PINK_WOOL)
                            .input(Items.PINK_PETALS)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.MIKU_PLUSH_MONITORING)
                            .input(ModBlocks.MIKU_PLUSH)
                            .input(Items.BROWN_WOOL)
                            .input(Items.SPYGLASS)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);
                }
                //TETO
                {
                    createShaped(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH)
                            .pattern("121")
                            .pattern("131")
                            .input('1', Items.RED_WOOL)
                            .input('2', Items.WHITE_WOOL)
                            .input('3', Items.LIGHT_GRAY_WOOL)
                            .criterion(hasItem(Items.RED_WOOL), conditionsFromItem(Items.RED_WOOL))
                            .criterion(hasItem(Items.WHITE_WOOL), conditionsFromItem(Items.WHITE_WOOL))
                            .criterion(hasItem(Items.LIGHT_GRAY_WOOL), conditionsFromItem(Items.LIGHT_GRAY_WOOL))
                            .offerTo(exporter);

                    createShaped(RecipeCategory.TOOLS, ModItems.TETO_PICKAXE_MESMERIZER)
                            .pattern("121")
                            .input('1', Items.DIAMOND)
                            .input('2', ModBlocks.TETO_PLUSH_MESMERIZER)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH_MESMERIZER), conditionsFromItem(ModBlocks.TETO_PLUSH_MESMERIZER))
                            .offerTo(exporter);
                    
                    createShaped(RecipeCategory.TOOLS, ModItems.TETO_PICKAXE)
                            .pattern("121")
                            .input('1', Items.DIAMOND)
                            .input('2', ModBlocks.TETO_PLUSH)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH), conditionsFromItem(ModBlocks.TETO_PLUSH))
                            .criterion(hasItem(Items.DIAMOND), conditionsFromItem(Items.DIAMOND))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH_MESMERIZER)
                            .input(ModBlocks.TETO_PLUSH)
                            .input(Items.RED_WOOL, 2)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH), conditionsFromItem(ModBlocks.TETO_PLUSH))
                            .offerTo(exporter);

                    

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH_SHADOW)
                            .input(ModBlocks.TETO_PLUSH)
                            .input(Items.BLACK_WOOL)
                            .input(Items.REDSTONE)
                            .criterion(hasItem(ModBlocks.MIKU_PLUSH), conditionsFromItem(ModBlocks.MIKU_PLUSH))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH_BIRDBRAIN)
                            .input(ModBlocks.TETO_PLUSH)
                            .input(Items.WHEAT_SEEDS)
                            .input(Items.EGG)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH), conditionsFromItem(ModBlocks.TETO_PLUSH))
                            .offerTo(exporter);

                    createShaped(RecipeCategory.TOOLS, ModItems.TETO_PICKAXE_BIRDBRAIN)
                            .pattern("121")
                            .input('1', Items.DIAMOND)
                            .input('2', ModBlocks.TETO_PLUSH_BIRDBRAIN)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH_BIRDBRAIN), conditionsFromItem(ModBlocks.TETO_PLUSH_BIRDBRAIN))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH_REGRET_ROCK)
                            .input(ModBlocks.TETO_PLUSH)
                            .input(Items.PURPLE_DYE)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH), conditionsFromItem(ModBlocks.TETO_PLUSH))
                            .offerTo(exporter);

                    createShaped(RecipeCategory.TOOLS, ModItems.TETO_PICKAXE_REGRET_ROCK)
                            .pattern("121")
                            .input('1', Items.DIAMOND)
                            .input('2', ModBlocks.TETO_PLUSH_REGRET_ROCK)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH_REGRET_ROCK), conditionsFromItem(ModBlocks.TETO_PLUSH_REGRET_ROCK))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH_DONT_BELIEVE_IN_T)
                            .input(ModBlocks.TETO_PLUSH)
                            .input(Items.WHITE_WOOL)
                            .input(Items.RED_WOOL)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH), conditionsFromItem(ModBlocks.TETO_PLUSH))
                            .offerTo(exporter);

                    createShaped(RecipeCategory.TOOLS, ModItems.TETO_PICKAXE_DONT_BELIEVE_IN_T)
                            .pattern("121")
                            .input('1', Items.DIAMOND)
                            .input('2', ModBlocks.TETO_PLUSH_DONT_BELIEVE_IN_T)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH_DONT_BELIEVE_IN_T), conditionsFromItem(ModBlocks.TETO_PLUSH_DONT_BELIEVE_IN_T))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH_LIAR_DANCER)
                            .input(ModBlocks.TETO_PLUSH)
                            .input(Items.BLACK_STAINED_GLASS, 2)
                            .input(Items.WHITE_WOOL)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH), conditionsFromItem(ModBlocks.TETO_PLUSH))
                            .offerTo(exporter);

                    createShaped(RecipeCategory.TOOLS, ModItems.TETO_PICKAXE_LIAR_DANCER)
                            .pattern("121")
                            .input('1', Items.DIAMOND)
                            .input('2', ModBlocks.TETO_PLUSH_LIAR_DANCER)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH_LIAR_DANCER), conditionsFromItem(ModBlocks.TETO_PLUSH_LIAR_DANCER))
                            .offerTo(exporter);

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH_WHATCHACALLITSNAME)
                            .input(ModBlocks.TETO_PLUSH)
                            .input(Items.GLASS, 2)
                            .input(Items.RED_WOOL)
                            .input(Items.ORANGE_WOOL)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH), conditionsFromItem(ModBlocks.TETO_PLUSH))
                            .offerTo(exporter);

                    /*createShaped(RecipeCategory.TOOLS, ModItems.TETO_PICKAXE_WHATCHACALLITSNAME)
                            .pattern("121")
                            .input('1', Items.DIAMOND)
                            .input('2', ModBlocks.TETO_PLUSH_WHATCHACALLITSNAME)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH_WHATCHACALLITSNAME), conditionsFromItem(ModBlocks.TETO_PLUSH_WHATCHACALLITSNAME))
                            .offerTo(exporter);*/

                    createShapeless(RecipeCategory.DECORATIONS, ModBlocks.TETO_PLUSH_SOME_MORE_OF_THAT_SONG)
                            .input(ModBlocks.TETO_PLUSH)
                            .input(Items.LIGHT_BLUE_WOOL, 1)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH), conditionsFromItem(ModBlocks.TETO_PLUSH))
                            .offerTo(exporter);

                    createShaped(RecipeCategory.TOOLS, ModItems.TETO_PICKAXE_SOME_MORE_OF_THAT_SONG)
                            .pattern("121")
                            .input('1', Items.DIAMOND)
                            .input('2', ModBlocks.TETO_PLUSH_SOME_MORE_OF_THAT_SONG)
                            .criterion(hasItem(ModBlocks.TETO_PLUSH_SOME_MORE_OF_THAT_SONG), conditionsFromItem(ModBlocks.TETO_PLUSH_SOME_MORE_OF_THAT_SONG))
                            .offerTo(exporter);
                }
            }
        };
    }

    @Override
    public String getName() {
        return "";
    }
}








