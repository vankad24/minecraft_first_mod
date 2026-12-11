package com.example.examplemod;



import com.example.examplemod.items.YummyBall;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.function.Supplier;

public class ModItems {

    public static ArrayList<RegistryObject<Item>> registered_items = new ArrayList<>();

    public static final DeferredRegister<Item> ITEMS_REGISTER =
            DeferredRegister.create(
                    ForgeRegistries.ITEMS,
                    Main.MOD_ID
            );

    public static RegistryObject<Item> register(String name, Supplier<Item> itemConstructor){
        var item = ITEMS_REGISTER.register(name, itemConstructor);
        registered_items.add(item);
        return item;
    }

    public static RegistryObject<Item> register_base_on_block(RegistryObject<Block> block){
        return register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static final RegistryObject<Item> FIRST_BLOCK_ITEM = register_base_on_block(ModBlocks.FIRST_BLOCK);

    public static final RegistryObject<Item> YUMMY_BALL = register("yummy_ball", YummyBall::new);

}

