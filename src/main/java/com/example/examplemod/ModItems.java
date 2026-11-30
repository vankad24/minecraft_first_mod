package com.example.examplemod;



import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(
                    ForgeRegistries.ITEMS,
                    Main.MOD_ID
            );

    public static final RegistryObject<Item> RUBY_BLOCK_ITEM =
            ITEMS.register("first_block", () ->
                    new BlockItem(
                            ModBlocks.RUBY_BLOCK.get(),
                            new Item.Properties()
                    )
            );
}

